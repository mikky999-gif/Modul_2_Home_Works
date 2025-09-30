package org.skypro.skyshop.base;

import org.skypro.skyshop.BestResultNotFound;
import org.skypro.skyshop.Searchable;

import java.util.*;

public class SearchEngine {
    private Set<Searchable> elements;

    public SearchEngine(int initialCapacity) {
        elements = new HashSet<>(initialCapacity);
    }

    public void add(Searchable element) {
        elements.add(element);
    }
    private static class NameLengthComparator implements Comparator<Searchable> {
        @Override
        public int compare(Searchable s1, Searchable s2) {
            String name1 = s1.getObjectName();
            String name2 = s2.getObjectName();

            int lengthComparison = Integer.compare(name1.length(), name2.length());

            if (lengthComparison == 0) {
                return name1.compareTo(name2);
            }

            return lengthComparison;
        }
    }

    public SortedSet<Searchable> search(String query) {
        SortedSet<Searchable> result = new TreeSet<>(new NameLengthComparator());

        for (Searchable item : elements) {
            if (item.searchTerm().contains(query)) {
                result.add(item);
            }
        }

        return result;
    }
/*
    public Set<Searchable> search(String query) {
        Set<Searchable> result = new TreeSet<Searchable>();
        for (Searchable item : elements) {
            if (item.searchTerm().contains(query)) {
                result.add(item);
            }
        }
        return Set.of();
    }*/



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