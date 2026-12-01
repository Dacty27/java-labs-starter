package edu.course.lab06.generics;

import java.util.Objects;

public final class Box<T> {
    private T value;

    public Box(T value) {
        this.value = Objects.requireNonNull(value, "value");
    }

    public T get() {
        return value;
    }

    public void set(T value) {
        this.value = Objects.requireNonNull(value, "value");
    }
}