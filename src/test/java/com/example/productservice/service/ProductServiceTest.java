package com.example.productservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.productservice.exception.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

class ProductServiceTest {

    private final ProductService service = new ProductService();

    @Test
    void findAllReturnsThreeProducts() {
        assertEquals(3, service.findAll().size());
    }

    @Test
    void findByIdReturnsMatchingProduct() {
        assertEquals("Laptop", service.findById(1).name());
    }

    @Test
    void findByIdThrowsWhenMissing() {
        assertThrows(ProductNotFoundException.class, () -> service.findById(99));
    }

      @Test
    void applyDiscountReducesPrice() {
        assertEquals(new BigDecimal("49500.00"), service.applyDiscount(1, 10).price());
    }

}
