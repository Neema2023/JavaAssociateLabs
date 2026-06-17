package com.assessment.lab1.warehouse;

import com.assessment.lab1.model.Product;

import java.util.ArrayList;
import java.util.List;

public class WarehouseStore<T extends Product> {

    private final List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public void removeItem(String id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    public List<T> findByCategory(String category) {
        return items.stream()
                .filter(item ->
                        item.getCategory()
                                .equalsIgnoreCase(category))
                .toList();
    }

    public List<T> getItems() {
        return items;
    }
}