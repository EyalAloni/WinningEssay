package com.example.winningessay.model;

public class EssayItem {
    private String author_name;
    private double language;
    private double content;
    private int general;
    private String writing_beginning;

    public EssayItem(String author_name, double language, double content, int general, String writing_beginning) {
        this.author_name = author_name;
        this.language = language;
        this.content = content;
        this.general = general;
        this.writing_beginning = writing_beginning;
    }

    public String getAuthor_name() {
        return author_name;
    }

    public void setAuthor_name(String author_name) {
        this.author_name = author_name;
    }

    public double getLanguage() {
        return language;
    }

    public void setLanguage(double language) {
        this.language = language;
    }

    public double getContent() {
        return content;
    }

    public void setContent(double content) {
        this.content = content;
    }

    public int getGeneral() {
        return general;
    }

    public void setGeneral(int general) {
        this.general = general;
    }

    public String getWriting_beginning() {
        return writing_beginning;
    }

    public void setWriting_beginning(String writing_beginning) {
        this.writing_beginning = writing_beginning;
    }
}
