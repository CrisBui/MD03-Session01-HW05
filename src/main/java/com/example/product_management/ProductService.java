package com.example.product_management;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> list = new ArrayList<>(List.of(
            new Product(1L, "Product 1", 10.0),
            new Product(2L, "Product 2", 20.0),
            new Product(3L, "Product 3", 30.0)
    ));

    List<Product> getAllProducts() {
        return this.list;
    }

    private long nextId = 4L;

    public Product createProduct(Product product) {
        product.setId(nextId++);
        list.add(product);
        return product;
    }

    public Product updateProduct(Long id, Product product) {
        Product productToUpdate = list.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
        if (productToUpdate != null) {
            productToUpdate.setName(product.getName());
            productToUpdate.setPrice(product.getPrice());
            return productToUpdate;
        }
        return null;
    }

    public boolean deleteProduct(Long id) {
        return list.removeIf(p -> p.getId().equals(id));
    }

}
