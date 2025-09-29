package org.skypro.skyshop.base;

import org.skypro.skyshop.BestResultNotFound;
import org.skypro.skyshop.Searchable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private List<Searchable> elements;

    public SearchEngine(int initialCapacity) {
        elements = new ArrayList<>(initialCapacity);
    }

    public void add(Searchable element) {
        elements.add(element);
    }

    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> result = new TreeMap<>(); // Используем TreeMap для автоматической сортировки по ключам
        for (Searchable item : elements) {
            if (item.searchTerm().contains(query)) {
                result.put(item.getObjectName(), item); // Ключ — имя объекта, значение — сам объект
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

        for (Searchable item : elements) {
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
        if (maxCount <= 0) {
            throw new BestResultNotFound("Не удалось найти лучшее совпадение");
        }
        return bestMatch;
    }

    public int countOccurrences(String text, String subStr) {
        int count = 0;
        int startIndex = 0;
        while (true) {
            int foundIndex = text.indexOf(subStr, startIndex);
            if (foundIndex == -1) break;
            count++;
            startIndex = foundIndex + subStr.length();
        }
        return count;
    }
}