package org.skypro.skyshop.base;

import org.skypro.skyshop.BestResultNotFound;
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
        Searchable[] result = new Searchable[10];
        int index = 0;
        for (int i = 0; i < currentSize && index < 10; i++) {
            if (elements[i].searchTerm().contains(query)) {
                result[index++] = elements[i];
            }
        }
        return result;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound("Строка поиска не задана или пустая.");
        }
        Searchable bestMatch = null;
        int maxCount = -1;

        for (int i = 0; i < currentSize; i++) {
            Searchable item = elements[i];
            if (item != null) {
                String searchTerm = item.searchTerm().toLowerCase();
                String searchLower = search.toLowerCase();
                int count = countOccurrences(searchTerm, searchLower);

                if (count > maxCount) {
                    maxCount = count;
                    bestMatch = item;
                }
            }
        }
        if (maxCount <=0) {
            throw new BestResultNotFound("Не удалось найти лучшее совпадение");
        }
        return bestMatch;
    }

    public int countOccurrences(String text, String subStr) {
        int count = 0;
        int startIndex = 0;
        while(true) {
            int foundIndex = text.indexOf(subStr, startIndex);
            if(foundIndex == -1) break;
            count++;
            startIndex = foundIndex + subStr.length();
        }
        return count;
    }
}