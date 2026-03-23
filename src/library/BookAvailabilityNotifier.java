/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

/**
 *
 * @author Kavinda Chathuranga
 */
import java.util.ArrayList;
import java.util.List;

public class BookAvailabilityNotifier {

    private List<LibraryMember> members = new ArrayList<>();

    // Register an observer
    public void registerMember(LibraryMember m) {
        members.add(m);
        System.out.println("[Observer] Registered: " +
            ((RegisteredUser) m).getName());
    }

    // Remove an observer
    public void removeMember(LibraryMember m) {
        members.remove(m);
    }

    // Notify ALL observers when a book is returned
    public void bookReturned(String title) {
        System.out.println("[System] Book returned: '" + title + "'");
        System.out.println("[System] Notifying " + members.size() + " member(s)...");
        for (LibraryMember m : members) {
            m.onBookAvailable(title);
        }
    }
}