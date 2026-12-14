package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import com.example.product.ProductServiceGrpc.ProductServiceBlockingStub;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT).usePlaintext().build();

        // TODO: Create generated blocking/asynchronous stub(s).
        ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);

        // TODO: Test GetProduct and GetAvailableProducts.

        Product p1 = stub.getProduct(ProductRequest.newBuilder().setProductId(1).build());
        Product p2 = stub.getProduct(ProductRequest.newBuilder().setProductId(2).build());
        Product p4 = stub.getProduct(ProductRequest.newBuilder().setProductId(4).build());

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p4);

        ProductListResponse availableResponse = stub.getAvailableProducts(
                ProductListRequest.newBuilder().build());
        System.out.println(availableResponse);

        // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
        Product deadlineProduct = stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                .getProduct(ProductRequest.newBuilder().setProductId(1).build());
        System.out.println(deadlineProduct);

        Product deadlineNotFoundProduct = stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                .getProduct(ProductRequest.newBuilder().setProductId(1).build());
        System.out.println(deadlineNotFoundProduct);

        try {
            stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                    .getProduct(ProductRequest.newBuilder().setProductId(999).build());
        } catch (StatusRuntimeException e) {
            System.out.println("Expected error: " + e.getStatus());
        }

        // TODO: Consume StreamProducts and display products as they arrive.
        ProductListRequest streamRequest = ProductListRequest.newBuilder().build();

        Iterator<Product> products = stub.streamProducts(streamRequest);

        while (products.hasNext()) {
            Product product = products.next();
            System.out.println("Product: " + product);
        }

        // TODO: Shut down the channel in a finally block.
        channel.shutdown().awaitTermination(1, TimeUnit.SECONDS);
    }
}
