package org.skypro.skyshop.base;

import org.skypro.skyshop.Searchable;

public final class Article implements Searchable {
    private final String articleTitle;
    private final String articleText;

    public Article(String articleText, String articleTitle) {
        this.articleText = articleText;
        this.articleTitle = articleTitle;
    }

    @Override
    public String searchTerm() {
        return articleTitle + "`/n" + articleText;
    }

    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String getObjectName() {
        return articleTitle;
    }

    @Override
    public String getStringRepresentation() {
        return getObjectName() + " — " + getContentType();
    }

    @Override
    public String toString() {
        return articleTitle + "\n" + articleText;
    }
}