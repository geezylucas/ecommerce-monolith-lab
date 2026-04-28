package com.codigofacilito.catalog.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: catalog.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CatalogServiceGrpc {

  private CatalogServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "ecommerce.catalog.CatalogService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.ProductRequest,
      com.codigofacilito.catalog.grpc.ProductInfo> getGetProductMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProduct",
      requestType = com.codigofacilito.catalog.grpc.ProductRequest.class,
      responseType = com.codigofacilito.catalog.grpc.ProductInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.ProductRequest,
      com.codigofacilito.catalog.grpc.ProductInfo> getGetProductMethod() {
    io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.ProductRequest, com.codigofacilito.catalog.grpc.ProductInfo> getGetProductMethod;
    if ((getGetProductMethod = CatalogServiceGrpc.getGetProductMethod) == null) {
      synchronized (CatalogServiceGrpc.class) {
        if ((getGetProductMethod = CatalogServiceGrpc.getGetProductMethod) == null) {
          CatalogServiceGrpc.getGetProductMethod = getGetProductMethod =
              io.grpc.MethodDescriptor.<com.codigofacilito.catalog.grpc.ProductRequest, com.codigofacilito.catalog.grpc.ProductInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProduct"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.codigofacilito.catalog.grpc.ProductRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.codigofacilito.catalog.grpc.ProductInfo.getDefaultInstance()))
              .setSchemaDescriptor(new CatalogServiceMethodDescriptorSupplier("GetProduct"))
              .build();
        }
      }
    }
    return getGetProductMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.ProductPriceRequest,
      com.codigofacilito.catalog.grpc.ProductPriceResponse> getGetProductPriceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProductPrice",
      requestType = com.codigofacilito.catalog.grpc.ProductPriceRequest.class,
      responseType = com.codigofacilito.catalog.grpc.ProductPriceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.ProductPriceRequest,
      com.codigofacilito.catalog.grpc.ProductPriceResponse> getGetProductPriceMethod() {
    io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.ProductPriceRequest, com.codigofacilito.catalog.grpc.ProductPriceResponse> getGetProductPriceMethod;
    if ((getGetProductPriceMethod = CatalogServiceGrpc.getGetProductPriceMethod) == null) {
      synchronized (CatalogServiceGrpc.class) {
        if ((getGetProductPriceMethod = CatalogServiceGrpc.getGetProductPriceMethod) == null) {
          CatalogServiceGrpc.getGetProductPriceMethod = getGetProductPriceMethod =
              io.grpc.MethodDescriptor.<com.codigofacilito.catalog.grpc.ProductPriceRequest, com.codigofacilito.catalog.grpc.ProductPriceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProductPrice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.codigofacilito.catalog.grpc.ProductPriceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.codigofacilito.catalog.grpc.ProductPriceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CatalogServiceMethodDescriptorSupplier("GetProductPrice"))
              .build();
        }
      }
    }
    return getGetProductPriceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.StockReservationRequest,
      com.codigofacilito.catalog.grpc.StockReservationResponse> getReserveStockMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReserveStock",
      requestType = com.codigofacilito.catalog.grpc.StockReservationRequest.class,
      responseType = com.codigofacilito.catalog.grpc.StockReservationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.StockReservationRequest,
      com.codigofacilito.catalog.grpc.StockReservationResponse> getReserveStockMethod() {
    io.grpc.MethodDescriptor<com.codigofacilito.catalog.grpc.StockReservationRequest, com.codigofacilito.catalog.grpc.StockReservationResponse> getReserveStockMethod;
    if ((getReserveStockMethod = CatalogServiceGrpc.getReserveStockMethod) == null) {
      synchronized (CatalogServiceGrpc.class) {
        if ((getReserveStockMethod = CatalogServiceGrpc.getReserveStockMethod) == null) {
          CatalogServiceGrpc.getReserveStockMethod = getReserveStockMethod =
              io.grpc.MethodDescriptor.<com.codigofacilito.catalog.grpc.StockReservationRequest, com.codigofacilito.catalog.grpc.StockReservationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReserveStock"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.codigofacilito.catalog.grpc.StockReservationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.codigofacilito.catalog.grpc.StockReservationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CatalogServiceMethodDescriptorSupplier("ReserveStock"))
              .build();
        }
      }
    }
    return getReserveStockMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CatalogServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CatalogServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CatalogServiceStub>() {
        @java.lang.Override
        public CatalogServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CatalogServiceStub(channel, callOptions);
        }
      };
    return CatalogServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CatalogServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CatalogServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CatalogServiceBlockingStub>() {
        @java.lang.Override
        public CatalogServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CatalogServiceBlockingStub(channel, callOptions);
        }
      };
    return CatalogServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CatalogServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CatalogServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CatalogServiceFutureStub>() {
        @java.lang.Override
        public CatalogServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CatalogServiceFutureStub(channel, callOptions);
        }
      };
    return CatalogServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     * <pre>
     * Obtiene información de un producto (precio, stock, disponibilidad)
     * </pre>
     */
    default void getProduct(com.codigofacilito.catalog.grpc.ProductRequest request,
        io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.ProductInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductMethod(), responseObserver);
    }

    /**
     * <pre>
     * Obtiene precio con cálculo de total para una cantidad específica
     * </pre>
     */
    default void getProductPrice(com.codigofacilito.catalog.grpc.ProductPriceRequest request,
        io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.ProductPriceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductPriceMethod(), responseObserver);
    }

    /**
     * <pre>
     * Reserva stock para una orden (idempotente por order_id)
     * </pre>
     */
    default void reserveStock(com.codigofacilito.catalog.grpc.StockReservationRequest request,
        io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.StockReservationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReserveStockMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CatalogService.
   */
  public static abstract class CatalogServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CatalogServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CatalogService.
   */
  public static final class CatalogServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CatalogServiceStub> {
    private CatalogServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CatalogServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CatalogServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Obtiene información de un producto (precio, stock, disponibilidad)
     * </pre>
     */
    public void getProduct(com.codigofacilito.catalog.grpc.ProductRequest request,
        io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.ProductInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Obtiene precio con cálculo de total para una cantidad específica
     * </pre>
     */
    public void getProductPrice(com.codigofacilito.catalog.grpc.ProductPriceRequest request,
        io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.ProductPriceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductPriceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Reserva stock para una orden (idempotente por order_id)
     * </pre>
     */
    public void reserveStock(com.codigofacilito.catalog.grpc.StockReservationRequest request,
        io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.StockReservationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReserveStockMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CatalogService.
   */
  public static final class CatalogServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CatalogServiceBlockingStub> {
    private CatalogServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CatalogServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CatalogServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Obtiene información de un producto (precio, stock, disponibilidad)
     * </pre>
     */
    public com.codigofacilito.catalog.grpc.ProductInfo getProduct(com.codigofacilito.catalog.grpc.ProductRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Obtiene precio con cálculo de total para una cantidad específica
     * </pre>
     */
    public com.codigofacilito.catalog.grpc.ProductPriceResponse getProductPrice(com.codigofacilito.catalog.grpc.ProductPriceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductPriceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Reserva stock para una orden (idempotente por order_id)
     * </pre>
     */
    public com.codigofacilito.catalog.grpc.StockReservationResponse reserveStock(com.codigofacilito.catalog.grpc.StockReservationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReserveStockMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CatalogService.
   */
  public static final class CatalogServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CatalogServiceFutureStub> {
    private CatalogServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CatalogServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CatalogServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Obtiene información de un producto (precio, stock, disponibilidad)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.codigofacilito.catalog.grpc.ProductInfo> getProduct(
        com.codigofacilito.catalog.grpc.ProductRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Obtiene precio con cálculo de total para una cantidad específica
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.codigofacilito.catalog.grpc.ProductPriceResponse> getProductPrice(
        com.codigofacilito.catalog.grpc.ProductPriceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductPriceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Reserva stock para una orden (idempotente por order_id)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.codigofacilito.catalog.grpc.StockReservationResponse> reserveStock(
        com.codigofacilito.catalog.grpc.StockReservationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReserveStockMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PRODUCT = 0;
  private static final int METHODID_GET_PRODUCT_PRICE = 1;
  private static final int METHODID_RESERVE_STOCK = 2;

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
        case METHODID_GET_PRODUCT:
          serviceImpl.getProduct((com.codigofacilito.catalog.grpc.ProductRequest) request,
              (io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.ProductInfo>) responseObserver);
          break;
        case METHODID_GET_PRODUCT_PRICE:
          serviceImpl.getProductPrice((com.codigofacilito.catalog.grpc.ProductPriceRequest) request,
              (io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.ProductPriceResponse>) responseObserver);
          break;
        case METHODID_RESERVE_STOCK:
          serviceImpl.reserveStock((com.codigofacilito.catalog.grpc.StockReservationRequest) request,
              (io.grpc.stub.StreamObserver<com.codigofacilito.catalog.grpc.StockReservationResponse>) responseObserver);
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
          getGetProductMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.codigofacilito.catalog.grpc.ProductRequest,
              com.codigofacilito.catalog.grpc.ProductInfo>(
                service, METHODID_GET_PRODUCT)))
        .addMethod(
          getGetProductPriceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.codigofacilito.catalog.grpc.ProductPriceRequest,
              com.codigofacilito.catalog.grpc.ProductPriceResponse>(
                service, METHODID_GET_PRODUCT_PRICE)))
        .addMethod(
          getReserveStockMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.codigofacilito.catalog.grpc.StockReservationRequest,
              com.codigofacilito.catalog.grpc.StockReservationResponse>(
                service, METHODID_RESERVE_STOCK)))
        .build();
  }

  private static abstract class CatalogServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CatalogServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.codigofacilito.catalog.grpc.CatalogProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CatalogService");
    }
  }

  private static final class CatalogServiceFileDescriptorSupplier
      extends CatalogServiceBaseDescriptorSupplier {
    CatalogServiceFileDescriptorSupplier() {}
  }

  private static final class CatalogServiceMethodDescriptorSupplier
      extends CatalogServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CatalogServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (CatalogServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CatalogServiceFileDescriptorSupplier())
              .addMethod(getGetProductMethod())
              .addMethod(getGetProductPriceMethod())
              .addMethod(getReserveStockMethod())
              .build();
        }
      }
    }
    return result;
  }
}
