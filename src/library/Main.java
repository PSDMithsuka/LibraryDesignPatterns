/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

/**
 *
 * @author Kavinda Chathuranga
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  Library Book Management System");
        System.out.println("========================================");

        // ---- SINGLETON PATTERN DEMO ----
        System.out.println("=== Singleton Pattern Demo ===");
        LibraryDatabase db1 = LibraryDatabase.getInstance();
        LibraryDatabase db2 = LibraryDatabase.getInstance();
        System.out.println("[Test] db1 == db2 (same instance?): " + (db1 == db2));

        db1.displayAllBooks();

        // Add a new book via db1
        db1.addBook(new Book("Refactoring", "Martin Fowler", true));

        // db2 sees the same change (they are the same object)
        System.out.println("[Test] Total books via db2: " + db2.getBooks().size());

        // ---- OBSERVER PATTERN DEMO ----
        System.out.println("=== Observer Pattern Demo ===");
        BookAvailabilityNotifier notifier = new BookAvailabilityNotifier();

        RegisteredUser alice = new RegisteredUser("Alice");
        RegisteredUser bob   = new RegisteredUser("Bob");
        RegisteredUser carol = new RegisteredUser("Carol");

        notifier.registerMember(alice);
        notifier.registerMember(bob);
        notifier.registerMember(carol);

        // Simulate a book being returned
        notifier.bookReturned("Design Patterns");

        // Carol unsubscribes
        System.out.println("[System] Carol unregistered.");
        notifier.removeMember(carol);

        // Another book returned - Carol won't get this one
        notifier.bookReturned("Clean Code");

        System.out.println("========================================");
        System.out.println("  Program completed successfully!");
        System.out.println("========================================");
    }
}
