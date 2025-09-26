package org.skypro.skyshop;

public interface Searchable {

    String searchTerm();
    String getContentType();
    String getObjectName();

    default String getStringRepresentation() {
        return getObjectName() + " - " + getContentType();
    }
}