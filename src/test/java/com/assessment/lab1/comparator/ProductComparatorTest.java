package com.assessment.lab1.comparator;

import com.assessment.lab1.model.Product;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductComparatorTest {

    @Test
    void shouldSortByCategoryAscThenPriceDesc() {

        List<Product> products = new ArrayList<>();

        products.add(new Product("1", "TV", "Electronics", 800.0));
        products.add(new Product("2", "Phone", "Electronics", 1200.0));
        products.add(new Product("3", "Laptop", "Electronics", null));
        products.add(new Product("4", "Shirt", "Fashion", 50.0));
        products.add(new Product("5", "Shoes", "Fashion", 120.0));

        products.sort(ProductComparator.BY_CATEGORY_ASC_PRICE_DESC);

        assertEquals("Phone", products.get(0).getName());
        assertEquals("TV", products.get(1).getName());
        assertEquals("Laptop", products.get(2).getName());
        assertEquals("Shoes", products.get(3).getName());
        assertEquals("Shirt", products.get(4).getName());
    }
}