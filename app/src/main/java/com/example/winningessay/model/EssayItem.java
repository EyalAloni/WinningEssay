package com.example.winningessay.model;

public class EssayItem {

    private String authorId;
    private String essayId;
    private String authorName;
    private double language;
    private double content;
    private int general;
    private String writingPreview;

    public EssayItem(String authorId, String essayId, String authorName, double language, double content, int general, String writingPreview) {
        this.authorId = authorId;
        this.essayId = essayId;
        this.authorName = authorName;
        this.language = language;
        this.content = content;
        this.general = general;
        this.writingPreview = writingPreview;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public String getEssayId() {
        return essayId;
    }

    public void setEssayId(String essayId) {
        this.essayId = essayId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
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

    public String getWritingPreview() {
        return writingPreview;
    }

    public void setWritingPreview(String writingPreview) {
        this.writingPreview = writingPreview;
    }
}
