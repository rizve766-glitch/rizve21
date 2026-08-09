package src;

import java.util.ArrayList;

public class Library {

    ArrayList<String> books = new ArrayList<>();

    // Book add করার method
    public void addBook(String bookName) {
        books.add(bookName);
        System.out.println(bookName + " added to library.");
    }

    // সব বই দেখানোর method
    public void showBooks() {
        System.out.println("\n--- Available Books ---");

        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i));
            }
        }
    }

    // Book search করার method
    public void searchBook(String bookName) {
        if (books.contains(bookName)) {
            System.out.println(bookName + " is available.");
        } else {
            System.out.println(bookName + " is not available.");
        }
    }
}
