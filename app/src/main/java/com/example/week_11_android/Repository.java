package com.example.week_11_android;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
// A generic class that manages a list of any type of SoccerEntity
public class Repository<T extends SoccerEntity> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        if(item == null) throw new IllegalArgumentException("Item cannot be null");
        items.add(item);
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public List<T> filter(Predicate<T> condition) {
        return items.stream().filter(condition).collect(Collectors.toList());
    }

    public void sort(Comparator<T> comparator) {
        items.sort(comparator);
    }
}