package com.example.productservice.service;

import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.model.Product;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import java.math.RoundingMode;

/** Business logic. Data is held in memory, so no database is needed. */
@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(1, "Laptop", new BigDecimal("55000.00")),
            new Product(2, "Mouse", new BigDecimal("500.00")),
            new Product(3, "Keyboard", new BigDecimal("1500.00")));

    public List<Product> findAll() {
        return products;
    }

    public Product findById(long id) {
        return products.stream()
                .filter(p -> p.id() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

        public Product applyDiscount(long id, int percent) {
        Product product = findById(id);
        BigDecimal price = product.price()
                .multiply(BigDecimal.valueOf(100 - percent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return new Product(product.id(), product.name(), price);
    }
}
