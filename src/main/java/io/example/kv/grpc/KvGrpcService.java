package io.example.kv.grpc;

import com.google.protobuf.ByteString;
import io.example.kv.repository.KvRepository;
import io.grpc.Status;
import io.grpc.stub.ServerCallStreamObserver;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@GrpcService
public class KvGrpcService extends KvServiceGrpc.KvServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(KvGrpcService.class);
    private static final int RANGE_BATCH_SIZE = 10_000;

    private final KvRepository repository;

    public KvGrpcService(KvRepository repository) {
        this.repository = repository;
    }

    @Override
    public void put(PutRequest request, StreamObserver<PutResponse> responseObserver) {
        String key = request.getKey();
        if (key == null || key.isBlank()) {
            responseObserver.onError(Status.INVALID_ARGUMENT
                    .withDescription("key must not be blank")
                    .asRuntimeException());
            return;
        }
        try {
            byte[] value = request.hasValue() ? request.getValue().toByteArray() : null;
            repository.put(key, value);
            responseObserver.onNext(PutResponse.getDefaultInstance());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("put failed for key={}", key, e);
            responseObserver.onError(Status.INTERNAL.withCause(e).asRuntimeException());
        }
    }

    @Override
    public void get(GetRequest request, StreamObserver<GetResponse> responseObserver) {
        String key = request.getKey();
        try {
            KvRepository.GetResult result = repository.get(key);
            if (!result.found()) {
                responseObserver.onNext(GetResponse.newBuilder().setFound(false).build());
            } else {
                GetResponse.Builder builder = GetResponse.newBuilder().setFound(true);
                byte[] value = result.value();
                if (value != null) {
                    builder.setValue(ByteString.copyFrom(value));
                }
                responseObserver.onNext(builder.build());
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("get failed for key={}", key, e);
            responseObserver.onError(Status.INTERNAL.withCause(e).asRuntimeException());
        }
    }

    @Override
    public void delete(DeleteRequest request, StreamObserver<DeleteResponse> responseObserver) {
        String key = request.getKey();
        try {
            repository.delete(key);
            responseObserver.onNext(DeleteResponse.getDefaultInstance());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("delete failed for key={}", key, e);
            responseObserver.onError(Status.INTERNAL.withCause(e).asRuntimeException());
        }
    }

    @Override
    public void range(RangeRequest request, StreamObserver<RangeResponse> responseObserver) {
        String keySince = request.getKeySince();
        String keyTo    = request.getKeyTo();
        try {
            ServerCallStreamObserver<RangeResponse> serverObs =
                    (responseObserver instanceof ServerCallStreamObserver<?> s)
                            ? (ServerCallStreamObserver<RangeResponse>) s
                            : null;

            String cursor = keySince;
            boolean startInclusive = true;
            while (true) {
                if (serverObs != null && serverObs.isCancelled()) {
                    return;
                }
                KvRepository.RangeBatch batch = repository.rangeBatch(cursor, keyTo, RANGE_BATCH_SIZE, startInclusive);
                for (KvRepository.KvEntry e : batch.entries()) {
                    RangeResponse.Builder b = RangeResponse.newBuilder().setKey(e.key());
                    if (e.value() != null) {
                        b.setValue(ByteString.copyFrom(e.value()));
                    }
                    responseObserver.onNext(b.build());
                }
                if (batch.done() || batch.lastKey() == null) {
                    break;
                }
                cursor = batch.lastKey();
                startInclusive = false; // next time start strictly after the last key returned
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("range failed [{}, {}]", keySince, keyTo, e);
            responseObserver.onError(Status.INTERNAL.withCause(e).asRuntimeException());
        }
    }

    @Override
    public void count(CountRequest request, StreamObserver<CountResponse> responseObserver) {
        try {
            long count = repository.count();
            responseObserver.onNext(CountResponse.newBuilder().setCount(count).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("count failed", e);
            responseObserver.onError(Status.INTERNAL.withCause(e).asRuntimeException());
        }
    }
}
