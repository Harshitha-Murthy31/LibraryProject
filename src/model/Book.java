package model;

import java.time.LocalDate;

public class Book {
    private String id;
    private String title;
    private String author;
    private int quantity; // copies available
    private LocalDate dueDate; // for issued copy

    public Book(String id, String title, String author, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getQuantity() { return quantity; }
    public LocalDate getDueDate() { return dueDate; }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public void issue() {
        if (quantity > 0) {
            quantity--;
            dueDate = LocalDate.now().plusDays(7); // 7-day borrowing period
        }
    }

    public int returnBook() {
        quantity++;
        if (dueDate != null) {
            int lateDays = (int) java.time.temporal.ChronoUnit.DAYS.between(dueDate, LocalDate.now());
            dueDate = null; // reset after return
            return lateDays > 0 ? lateDays * 10 : 0; // ₹10/day late fee
        }
        return 0;
    }

    @Override
    public String toString() {
        String info = "ID: " + id + ", Title: " + title + ", Author: " + author + ", Copies Available: " + quantity;
        if (dueDate != null && quantity < 1) {
            info += ", Due Date: " + dueDate;
        }
        return info;
    }
}
