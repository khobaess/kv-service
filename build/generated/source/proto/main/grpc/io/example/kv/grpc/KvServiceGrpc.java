package io.example.kv.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.0)",
    comments = "Source: kv.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KvServiceGrpc {

  private KvServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "kv.KvService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<io.example.kv.grpc.PutRequest,
      io.example.kv.grpc.PutResponse> getPutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Put",
      requestType = io.example.kv.grpc.PutRequest.class,
      responseType = io.example.kv.grpc.PutResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.example.kv.grpc.PutRequest,
      io.example.kv.grpc.PutResponse> getPutMethod() {
    io.grpc.MethodDescriptor<io.example.kv.grpc.PutRequest, io.example.kv.grpc.PutResponse> getPutMethod;
    if ((getPutMethod = KvServiceGrpc.getPutMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getPutMethod = KvServiceGrpc.getPutMethod) == null) {
          KvServiceGrpc.getPutMethod = getPutMethod =
              io.grpc.MethodDescriptor.<io.example.kv.grpc.PutRequest, io.example.kv.grpc.PutResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Put"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.PutRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.PutResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Put"))
              .build();
        }
      }
    }
    return getPutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.example.kv.grpc.GetRequest,
      io.example.kv.grpc.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = io.example.kv.grpc.GetRequest.class,
      responseType = io.example.kv.grpc.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.example.kv.grpc.GetRequest,
      io.example.kv.grpc.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<io.example.kv.grpc.GetRequest, io.example.kv.grpc.GetResponse> getGetMethod;
    if ((getGetMethod = KvServiceGrpc.getGetMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getGetMethod = KvServiceGrpc.getGetMethod) == null) {
          KvServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<io.example.kv.grpc.GetRequest, io.example.kv.grpc.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.example.kv.grpc.DeleteRequest,
      io.example.kv.grpc.DeleteResponse> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = io.example.kv.grpc.DeleteRequest.class,
      responseType = io.example.kv.grpc.DeleteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.example.kv.grpc.DeleteRequest,
      io.example.kv.grpc.DeleteResponse> getDeleteMethod() {
    io.grpc.MethodDescriptor<io.example.kv.grpc.DeleteRequest, io.example.kv.grpc.DeleteResponse> getDeleteMethod;
    if ((getDeleteMethod = KvServiceGrpc.getDeleteMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getDeleteMethod = KvServiceGrpc.getDeleteMethod) == null) {
          KvServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<io.example.kv.grpc.DeleteRequest, io.example.kv.grpc.DeleteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.DeleteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.example.kv.grpc.RangeRequest,
      io.example.kv.grpc.RangeResponse> getRangeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Range",
      requestType = io.example.kv.grpc.RangeRequest.class,
      responseType = io.example.kv.grpc.RangeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<io.example.kv.grpc.RangeRequest,
      io.example.kv.grpc.RangeResponse> getRangeMethod() {
    io.grpc.MethodDescriptor<io.example.kv.grpc.RangeRequest, io.example.kv.grpc.RangeResponse> getRangeMethod;
    if ((getRangeMethod = KvServiceGrpc.getRangeMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getRangeMethod = KvServiceGrpc.getRangeMethod) == null) {
          KvServiceGrpc.getRangeMethod = getRangeMethod =
              io.grpc.MethodDescriptor.<io.example.kv.grpc.RangeRequest, io.example.kv.grpc.RangeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Range"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.RangeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.RangeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Range"))
              .build();
        }
      }
    }
    return getRangeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.example.kv.grpc.CountRequest,
      io.example.kv.grpc.CountResponse> getCountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Count",
      requestType = io.example.kv.grpc.CountRequest.class,
      responseType = io.example.kv.grpc.CountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.example.kv.grpc.CountRequest,
      io.example.kv.grpc.CountResponse> getCountMethod() {
    io.grpc.MethodDescriptor<io.example.kv.grpc.CountRequest, io.example.kv.grpc.CountResponse> getCountMethod;
    if ((getCountMethod = KvServiceGrpc.getCountMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getCountMethod = KvServiceGrpc.getCountMethod) == null) {
          KvServiceGrpc.getCountMethod = getCountMethod =
              io.grpc.MethodDescriptor.<io.example.kv.grpc.CountRequest, io.example.kv.grpc.CountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Count"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.CountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.example.kv.grpc.CountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Count"))
              .build();
        }
      }
    }
    return getCountMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KvServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KvServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KvServiceStub>() {
        @java.lang.Override
        public KvServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KvServiceStub(channel, callOptions);
        }
      };
    return KvServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KvServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KvServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KvServiceBlockingStub>() {
        @java.lang.Override
        public KvServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KvServiceBlockingStub(channel, callOptions);
        }
      };
    return KvServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KvServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KvServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KvServiceFutureStub>() {
        @java.lang.Override
        public KvServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KvServiceFutureStub(channel, callOptions);
        }
      };
    return KvServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void put(io.example.kv.grpc.PutRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.PutResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutMethod(), responseObserver);
    }

    /**
     */
    default void get(io.example.kv.grpc.GetRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     */
    default void delete(io.example.kv.grpc.DeleteRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.DeleteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     */
    default void range(io.example.kv.grpc.RangeRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.RangeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRangeMethod(), responseObserver);
    }

    /**
     */
    default void count(io.example.kv.grpc.CountRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.CountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCountMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KvService.
   */
  public static abstract class KvServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KvServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KvService.
   */
  public static final class KvServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KvServiceStub> {
    private KvServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KvServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KvServiceStub(channel, callOptions);
    }

    /**
     */
    public void put(io.example.kv.grpc.PutRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.PutResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void get(io.example.kv.grpc.GetRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void delete(io.example.kv.grpc.DeleteRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.DeleteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void range(io.example.kv.grpc.RangeRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.RangeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getRangeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void count(io.example.kv.grpc.CountRequest request,
        io.grpc.stub.StreamObserver<io.example.kv.grpc.CountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCountMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KvService.
   */
  public static final class KvServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KvServiceBlockingStub> {
    private KvServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KvServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KvServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public io.example.kv.grpc.PutResponse put(io.example.kv.grpc.PutRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.example.kv.grpc.GetResponse get(io.example.kv.grpc.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.example.kv.grpc.DeleteResponse delete(io.example.kv.grpc.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<io.example.kv.grpc.RangeResponse> range(
        io.example.kv.grpc.RangeRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getRangeMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.example.kv.grpc.CountResponse count(io.example.kv.grpc.CountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCountMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KvService.
   */
  public static final class KvServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KvServiceFutureStub> {
    private KvServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KvServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KvServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.example.kv.grpc.PutResponse> put(
        io.example.kv.grpc.PutRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.example.kv.grpc.GetResponse> get(
        io.example.kv.grpc.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.example.kv.grpc.DeleteResponse> delete(
        io.example.kv.grpc.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.example.kv.grpc.CountResponse> count(
        io.example.kv.grpc.CountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCountMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PUT = 0;
  private static final int METHODID_GET = 1;
  private static final int METHODID_DELETE = 2;
  private static final int METHODID_RANGE = 3;
  private static final int METHODID_COUNT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PUT:
          serviceImpl.put((io.example.kv.grpc.PutRequest) request,
              (io.grpc.stub.StreamObserver<io.example.kv.grpc.PutResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((io.example.kv.grpc.GetRequest) request,
              (io.grpc.stub.StreamObserver<io.example.kv.grpc.GetResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((io.example.kv.grpc.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<io.example.kv.grpc.DeleteResponse>) responseObserver);
          break;
        case METHODID_RANGE:
          serviceImpl.range((io.example.kv.grpc.RangeRequest) request,
              (io.grpc.stub.StreamObserver<io.example.kv.grpc.RangeResponse>) responseObserver);
          break;
        case METHODID_COUNT:
          serviceImpl.count((io.example.kv.grpc.CountRequest) request,
              (io.grpc.stub.StreamObserver<io.example.kv.grpc.CountResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getPutMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.example.kv.grpc.PutRequest,
              io.example.kv.grpc.PutResponse>(
                service, METHODID_PUT)))
        .addMethod(
          getGetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.example.kv.grpc.GetRequest,
              io.example.kv.grpc.GetResponse>(
                service, METHODID_GET)))
        .addMethod(
          getDeleteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.example.kv.grpc.DeleteRequest,
              io.example.kv.grpc.DeleteResponse>(
                service, METHODID_DELETE)))
        .addMethod(
          getRangeMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              io.example.kv.grpc.RangeRequest,
              io.example.kv.grpc.RangeResponse>(
                service, METHODID_RANGE)))
        .addMethod(
          getCountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.example.kv.grpc.CountRequest,
              io.example.kv.grpc.CountResponse>(
                service, METHODID_COUNT)))
        .build();
  }

  private static abstract class KvServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KvServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return io.example.kv.grpc.KvProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KvService");
    }
  }

  private static final class KvServiceFileDescriptorSupplier
      extends KvServiceBaseDescriptorSupplier {
    KvServiceFileDescriptorSupplier() {}
  }

  private static final class KvServiceMethodDescriptorSupplier
      extends KvServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KvServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (KvServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KvServiceFileDescriptorSupplier())
              .addMethod(getPutMethod())
              .addMethod(getGetMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getRangeMethod())
              .addMethod(getCountMethod())
              .build();
        }
      }
    }
    return result;
  }
}
