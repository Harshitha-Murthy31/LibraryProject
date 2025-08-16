package core;

import model.Book;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void listBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void issueBook(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) {
                if (book.isAvailable()) {
                    book.issue();
                    System.out.println("Book issued successfully! Due Date: " + book.getDueDate());
                } else {
                    System.out.println("No copies available!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void returnBook(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) {
                int fee = book.returnBook();
                System.out.println("Book returned successfully!");
                if (fee > 0) {
                    System.out.println("Late fee: ₹" + fee);
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void searchBook(String keyword) {
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
            }
        }
    }
}
