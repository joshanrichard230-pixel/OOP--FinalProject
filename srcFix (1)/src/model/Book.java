package model;

import java.util.Objects;

public class Book {
    private final String id;
    private String title;
    private String author;
    private int year;
    private int copies;

    public Book(String id, String title, String author, int year, int copies) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Book ID cannot be empty");
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title cannot be empty");
        if (copies < 0) throw new IllegalArgumentException("Copies cannot be negative");

        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.copies = copies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public int getCopies() { return copies; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }
    public void setCopies(int copies) {
        if (copies < 0) throw new IllegalArgumentException("Copies cannot be negative");
        this.copies = copies;
    }

    @Override
    public String toString() {
        return String.format("[Book] ID: %-5s | Title: %-20s | Author: %-15s | Year: %d | Copies: %d",
                id, title, author, year, copies);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
