package org.example;

import java.util.LinkedList;

public class MyHashSet<T> {
    private final LinkedList<T>[] table;

    public MyHashSet() {
        table = new LinkedList[10];
        for (int i = 0; i < table.length; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Вставить
    public boolean insert(T value) {
        int index = Math.abs(value.hashCode() % table.length);
        if (!table[index].contains(value)) {
            table[index].add(value);
            return true;
        }
        return false;
    }

    // Удалить
    public boolean remove(T value) {
        int index = Math.abs(value.hashCode() % table.length);
        return table[index].remove(value);
    }
}
