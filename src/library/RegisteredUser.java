/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

/**
 *
 * @author Kavinda Chathuranga
 */
public class RegisteredUser implements LibraryMember {

    private String name;

    public RegisteredUser(String name) {
        this.name = name;
    }

    @Override
    public void onBookAvailable(String bookTitle) {
        System.out.println("[Notification] Dear " + name +
                           ", the book '" + bookTitle +
                           "' is now available!");
    }

    public String getName() { return name; }
}
