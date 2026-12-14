package com.example.product.server;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import com.example.product.repository.ProductRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import java.util.List;

/**
 * TODO: After defining product.proto and generating sources, extend the
 * generated ProductServiceGrpc.ProductServiceImplBase class.
 *
 * Implement the three RPC methods required by the lab handout:
 * - GetProduct: unary response; use NOT_FOUND for an unknown ID.
 * - GetAvailableProducts: return one response containing available products.
 * - StreamProducts: send available products individually to the observer.
 */
public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    // TODO: Extend the generated service base class and override RPC methods.
    @Override
    public void getProduct(ProductRequest request, StreamObserver<Product> responseObserver) {
        Product product = repository.findById(request.getProductId()).orElse(null);

        if (product != null) {
            responseObserver.onNext(product);
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(Status.NOT_FOUND.asRuntimeException());
        }
    }

    @Override
    public void getAvailableProducts(ProductListRequest request, StreamObserver<ProductListResponse> responseObserver) {
        ProductListResponse response = ProductListResponse.newBuilder()
                .addAllProducts(repository.findAvailable())
                .build();

        if (response != null) {
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(Status.NOT_FOUND.asRuntimeException());
        }
    }

    @Override
    public void streamProducts(ProductListRequest request, StreamObserver<Product> responseObserver) {
        List<Product> availableProducts = repository.findAvailable();

        if (availableProducts != null) {
            for (int i = 0; i < availableProducts.size(); i++) {
                responseObserver.onNext(availableProducts.get(i));
            }
            responseObserver.onCompleted();
        }

        else {
            responseObserver.onError(Status.NOT_FOUND.asRuntimeException());
        }
    }
}
