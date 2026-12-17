package ru.job4j.collection;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class SimpleArrayList<T> implements SimpleList<T> {

    private T[] container;
    private int size;
    private int modCount;

    public SimpleArrayList(int capacity) {
        container = (T[]) new Object[capacity];
    }

    @Override
    public void add(T value) {
        if (size == container.length) {
            container = Arrays.copyOf(container, container.length * 2);
        }
        size++;
        container[modCount] = value;
    }

    @Override
    public T set(int index, T newValue) {
        return container[index] = newValue;
    }

    @Override
    public T remove(int index) {
   size--;
        return container[index] = null;
    }

    @Override
    public T get(int index) {
        return container[index];
    }

    @Override
    public int size() {

        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {

            @Override
            public boolean hasNext() {

                return modCount < size;
            }

            @Override
            public T next() {
                while (!hasNext()) {
                    throw new NoSuchElementException();
                }

                return container[modCount++];
            }
        };
    }
}