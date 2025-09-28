package org.skypro.skyshop.base;

import org.skypro.skyshop.BestResultNotFound;
import org.skypro.skyshop.Searchable;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

    private List<Searchable> elements;
    //int currentSize = 0;

    public SearchEngine(int initialCapacity) {
       elements = new ArrayList<>(initialCapacity);
    }

    public void add(Searchable element) {
        elements.add(element);
    }

    public List<Searchable> search(String query) {
        List<Searchable> result = new ArrayList<>();
        for (Searchable item : elements) {
            if (item.searchTerm().contains(query)) {
                result.add(item);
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