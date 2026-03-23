/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

import java.util.ArrayList;
import java.util.List;

public class LibraryDatabase {

    // Singleton: one private static instance
    private static volatile LibraryDatabase instance;
    private List<Book> books = new ArrayList<>();

    // Private constructor - no one can call new LibraryDatabase()
    private LibraryDatabase() {
        books.add(new Book("Clean Code", "Robert C. Martin", true));
        books.add(new Book("Design Patterns", "Gang of Four", false));
        books.add(new Book("Effective Java", "Joshua Bloch", true));
        System.out.println("[DB] LibraryDatabase instance created.");
    }

    // Thread-safe getInstance using double-checked locking
    public static LibraryDatabase getInstance() {
        if (instance == null) {
            synchronized (LibraryDatabase.class) {
                if (instance == null) {
                    instance = new LibraryDatabase();
                }
            }
        }
        return instance;
    }

    public List<Book> getBooks() { return books; }

    public void addBook(Book b) {
        books.add(b);
        System.out.println("[DB] Book added: " + b.getTitle());
    }

    public void displayAllBooks() {
        System.out.println("--- Book Catalogue ---");
        for (Book b : books) {
            System.out.println("  " + b);
        }
        System.out.println("----------------------");
    }
}