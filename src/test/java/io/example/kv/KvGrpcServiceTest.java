package io.example.kv;

import com.google.protobuf.ByteString;
import io.example.kv.grpc.*;
import io.example.kv.repository.KvRepository;
import io.grpc.inprocess.InProcessChannelBuilder;
import io.grpc.inprocess.InProcessServerBuilder;
import io.grpc.testing.GrpcCleanupRule;
import org.junit.Rule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KvGrpcServiceTest {

    @Rule
    public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();

    @Mock
    private KvRepository repository;

    private KvServiceGrpc.KvServiceBlockingStub stub;

    @BeforeEach
    void setUp() throws Exception {
        String serverName = InProcessServerBuilder.generateName();
        grpcCleanup.register(
                InProcessServerBuilder.forName(serverName)
                        .directExecutor()
                        .addService(new io.example.kv.grpc.KvGrpcService(repository))
                        .build()
                        .start()
        );
        stub = KvServiceGrpc.newBlockingStub(
                grpcCleanup.register(
                        InProcessChannelBuilder.forName(serverName).directExecutor().build()
                )
        );
    }

    // put

    @Test
    void put_withValue_callsRepository() {
        byte[] bytes = "hello".getBytes();
        stub.put(PutRequest.newBuilder()
                .setKey("k1")
                .setValue(ByteString.copyFrom(bytes))
                .build());
        verify(repository).put("k1", bytes);
    }

    @Test
    void put_withNullValue_passesNullToRepository() {
        stub.put(PutRequest.newBuilder().setKey("k2").build());
        verify(repository).put("k2", null);
    }

    // get

    @Test
    void get_existingKey_returnsValue() {
        when(repository.get("k1")).thenReturn(new KvRepository.GetResult(true, "world".getBytes()));
        GetResponse resp = stub.get(GetRequest.newBuilder().setKey("k1").build());
        assertTrue(resp.getFound());
        assertArrayEquals("world".getBytes(), resp.getValue().toByteArray());
    }

    @Test
    void get_missingKey_returnsNotFound() {
        when(repository.get("missing")).thenReturn(new KvRepository.GetResult(false, null));
        GetResponse resp = stub.get(GetRequest.newBuilder().setKey("missing").build());
        assertFalse(resp.getFound());
        assertFalse(resp.hasValue());
    }

    @Test
    void get_keyWithNullValue_returnsFoundWithNoBytes() {
        // Key exists in DB but value is null
        when(repository.get("k_null")).thenReturn(new KvRepository.GetResult(true, null));
        GetResponse resp = stub.get(GetRequest.newBuilder().setKey("k_null").build());
        assertTrue(resp.getFound());
        assertFalse(resp.hasValue());
    }

    // delete

    @Test
    void delete_delegatesToRepository() {
        stub.delete(DeleteRequest.newBuilder().setKey("k1").build());
        verify(repository).delete("k1");
    }

    // count

    @Test
    void count_returnsTotalFromRepository() {
        when(repository.count()).thenReturn(42L);
        CountResponse resp = stub.count(CountRequest.getDefaultInstance());
        assertEquals(42L, resp.getCount());
    }

    @Test
    void count_largeNumber_works() {
        when(repository.count()).thenReturn(5_000_000L);
        CountResponse resp = stub.count(CountRequest.getDefaultInstance());
        assertEquals(5_000_000L, resp.getCount());
    }
}
