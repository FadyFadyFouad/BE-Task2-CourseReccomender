package org.example;

public class Course {
    private int id;
    private String name;
    private String description;
    private int credit;
    private Author author;

    public Course(int id, String name, String description, int credit, Author author) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.credit = credit;
        this.author = author;
    }

    public Course(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
