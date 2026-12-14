package com.example.product.repository;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import com.example.product.Product;
import java.util.Random;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    private List<Product> products = new ArrayList<>();

    public ProductRepository() {
        for (int i = 0; i < 8; i++) {
            Random random = new Random();
            boolean random_availability = random.nextBoolean();
            products.add(Product.newBuilder()
                    .setProductId(i)
                    .setName("Product Example" + i)
                    .setDescription("Description Example " + i)
                    .setPrice(i * 10)
                    .setAvailable(random_availability)
                    .build());
        }
    }

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId() == productId) {
                return Optional.of(products.get(i));
            }
        }
        return Optional.empty();
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return products;
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        List<Product> availableProducts = new ArrayList<>();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getAvailable()) {
                availableProducts.add(products.get(i));
            }
        }
        return availableProducts;
    }
}
