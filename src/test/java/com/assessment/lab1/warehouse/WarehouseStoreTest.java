package com.assessment.lab1.warehouse;

import com.assessment.lab1.model.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WarehouseStoreTest {

    @Test
    void shouldAddProduct() {

        WarehouseStore<Product> store =
                new WarehouseStore<>();

        Product product =
                new Product(
                        "P001",
                        "Laptop",
                        "Electronics",
                        1000.0
                );

        store.addItem(product);

        assertEquals(
                1,
                store.getItems().size()
        );
    }

    @Test
    void shouldRemoveProduct() {

        WarehouseStore<Product> store =
                new WarehouseStore<>();

        Product product =
                new Product(
                        "P001",
                        "Laptop",
                        "Electronics",
                        1000.0
                );

        store.addItem(product);

        store.removeItem("P001");

        assertTrue(
                store.getItems().isEmpty()
        );
    }

    @Test
    void shouldFindProductsByCategory() {

        WarehouseStore<Product> store =
                new WarehouseStore<>();

        store.addItem(
                new Product(
                        "P001",
                        "Laptop",
                        "Electronics",
                        1000.0
                )
        );

        store.addItem(
                new Product(
                        "P002",
                        "Phone",
                        "Electronics",
                        500.0
                )
        );

        store.addItem(
                new Product(
                        "P003",
                        "Milk",
                        "Food",
                        3.0
                )
        );

        List<Product> electronics =
                store.findByCategory("Electronics");

        assertEquals(2, electronics.size());
    }
}