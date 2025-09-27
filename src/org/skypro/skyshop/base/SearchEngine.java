package org.skypro.skyshop.base;

import org.skypro.skyshop.Searchable;

public class SearchEngine {
    private Searchable[] elements;
    private int currentSize;

    public SearchEngine(int arraySize) {
        elements = new Searchable[arraySize];
        currentSize = 0;
    }

    public void add(Searchable element) {
        if (currentSize >= elements.length) {
            throw new IndexOutOfBoundsException("Массив заполнен");
        }
        elements[currentSize++] = element;
    }

    public Searchable[] search(String query) {
        Searchable[] result = new Searchable[5];
        int index = 0;

        for (int i = 0; i < currentSize && index < 5; i++) {
            if (elements[i].searchTerm().contains(query)) {
                result[index++] = elements[i];
            }
        }

        return result;
    }
}