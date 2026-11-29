package com.example.productservice.model;

import java.math.BigDecimal;

/** A product. A Java record is similar to a C# record. */
public record Product(long id, String name, BigDecimal price) {
}
