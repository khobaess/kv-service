package io.example.kv.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import io.tarantool.client.TarantoolClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@Repository
public class KvRepository {

    private static final Logger log = LoggerFactory.getLogger(KvRepository.class);
    private static final String SPACE_NAME = "KV";

    private static final int DEFAULT_RANGE_BATCH_SIZE = 10_000;

    private static final String LUA_GET =
            "local key = ...; return box.space." + SPACE_NAME + ":get{key}";

    private static final String LUA_PUT =
            "local key, value = ...; return box.space." + SPACE_NAME + ":replace{key, value}";

    private static final String LUA_DELETE =
            "local key = ...; return box.space." + SPACE_NAME + ":delete{key}";

    private static final String LUA_COUNT =
            "return box.space." + SPACE_NAME + ":count()";

    private static final String LUA_RANGE_BATCH =
            "local since_key, to_key, lim, start_inclusive = ...\n" +
            "local space = box.space." + SPACE_NAME + "\n" +
            "local it = start_inclusive and box.index.GE or box.index.GT\n" +
            "local rows = {}\n" +
            "local last = nil\n" +
            "local n = 0\n" +
            "for _, t in space.index.primary:pairs(since_key, { iterator = it }) do\n" +
            "  local k = t[1]\n" +
            "  if to_key ~= nil and k > to_key then break end\n" +
            "  rows[#rows + 1] = { t[1], t[2] }\n" +
            "  last = k\n" +
            "  n = n + 1\n" +
            "  if n >= lim then break end\n" +
            "end\n" +
            "local done = (last == nil)\n" +
            "return { rows, last, done }";

    private final TarantoolClient client;

    public KvRepository(TarantoolClient client) {
        this.client = client;
    }

    public void put(String key, byte[] value) {
        log.debug("put key={} valueIsNull={}", key, value == null);
        client.eval(LUA_PUT, List.of(key, value)).join();
    }

    public GetResult get(String key) {
        log.debug("get key={}", key);
        List<?> out = client.eval(LUA_GET, List.of(key)).join().get();
        if (out.isEmpty() || out.get(0) == null) {
            return new GetResult(false, null);
        }
        List<?> tuple = asList(out.get(0));
        if (tuple.isEmpty()) {
            return new GetResult(false, null);
        }
        Object rawValue = tuple.size() > 1 ? tuple.get(1) : null;
        return new GetResult(true, toByteArrayOrNull(rawValue));
    }

    public void delete(String key) {
        log.debug("delete key={}", key);
        client.eval(LUA_DELETE, List.of(key)).join();
    }

    public RangeBatch rangeBatch(String keySince, String keyTo, int limit, boolean startInclusive) {
        int effectiveLimit = limit > 0 ? limit : DEFAULT_RANGE_BATCH_SIZE;
        log.debug("rangeBatch since={} to={} limit={} startInclusive={}", keySince, keyTo, effectiveLimit, startInclusive);

        List<Object> out = client.eval(
                LUA_RANGE_BATCH,
                List.of(keySince, keyTo, effectiveLimit, startInclusive),
                new TypeReference<List<Object>>() {}
        ).join().get();

        if (out.isEmpty() || out.get(0) == null) {
            return new RangeBatch(List.of(), null, true);
        }

        List<?> packed = asList(out.get(0));
        List<?> rows = packed.size() > 0 && packed.get(0) != null ? asList(packed.get(0)) : List.of();
        String lastKey = packed.size() > 1 ? toStringOrNull(packed.get(1)) : null;
        boolean done = packed.size() > 2 && Boolean.TRUE.equals(packed.get(2));

        List<KvEntry> entries = new ArrayList<>(rows.size());
        for (Object rowObj : rows) {
            List<?> row = asList(rowObj);
            String k = row.size() > 0 ? toStringOrNull(row.get(0)) : null;
            Object v = row.size() > 1 ? row.get(1) : null;
            if (k != null) {
                entries.add(new KvEntry(k, toByteArrayOrNull(v)));
            }
        }
        return new RangeBatch(entries, lastKey, done || entries.isEmpty());
    }

    public long count() {
        log.debug("count");
        List<?> result = client.eval(LUA_COUNT).join().get();
        if (result.isEmpty() || result.get(0) == null) return 0L;
        Object raw = result.get(0);
        if (raw instanceof Number n) return n.longValue();
        return Long.parseLong(raw.toString());
    }

    public record GetResult(boolean found, byte[] value) {}

    public record KvEntry(String key, byte[] value) {}

    public record RangeBatch(List<KvEntry> entries, String lastKey, boolean done) {}

    private static List<?> asList(Object obj) {
        if (obj instanceof List<?> l) return l;
        throw new IllegalStateException("Expected List, got " + (obj == null ? "null" : obj.getClass().getName()));
    }

    private static String toStringOrNull(Object obj) {
        if (obj == null) return null;
        if (obj instanceof String s) return s;
        return obj.toString();
    }

    private static byte[] toByteArrayOrNull(Object raw) {
        if (raw == null) return null;
        if (raw instanceof byte[] b) return b;
        if (raw instanceof ByteBuffer bb) {
            ByteBuffer dup = bb.slice();
            byte[] out = new byte[dup.remaining()];
            dup.get(out);
            return out;
        }
        if (raw instanceof List<?> l) {
            byte[] out = new byte[l.size()];
            for (int i = 0; i < l.size(); i++) {
                Object n = l.get(i);
                out[i] = (byte) ((Number) n).intValue();
            }
            return out;
        }
        throw new IllegalStateException("Unsupported varbinary type: " + raw.getClass().getName());
    }
}
