package edu.course.lab06.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class Stack<T> {
    private final List<T> storage = new ArrayList<>();

    public void push(T value) {
        storage.add(Objects.requireNonNull(value, "null is not allowed"));
    }

    public T pop() {
        requireNotEmpty();
        return storage.remove(storage.size() - 1);
    }

    public T peek() {
        requireNotEmpty();
        return storage.get(storage.size() - 1);
    }

    public int size() {
        return storage.size();
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }

    private void requireNotEmpty() {
        if (storage.isEmpty()) {
            throw new NoSuchElementException("stack is empty");
        }
    }
}