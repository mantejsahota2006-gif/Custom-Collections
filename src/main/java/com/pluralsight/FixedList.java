package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {
    private List<T> items;
    private int maxSize;

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        if (items.size() >= maxSize) {
            throw new IllegalStateException("Cannot add more items. List is full (max size: " + maxSize + ").");
        }
        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }
}