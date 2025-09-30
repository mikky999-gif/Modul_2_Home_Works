package org.skypro.skyshop;

import java.util.Comparator;

public interface Searchable {

    String searchTerm();
    String getContentType();
    String getObjectName();

    default String getStringRepresentation() {
        return getObjectName() + " - " + getContentType();
    }

}