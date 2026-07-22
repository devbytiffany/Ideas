package Library;

import java.util.ArrayList;

public class Library {
    ArrayList<Book> books;

    Library() {
        books = new ArrayList<Book>();
    }

    void addBook(Book b) {
        books.add(b);
        System.out.println(b.title + " added to library.");
    }

    void showAllBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    Book findBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null; // not found
    }
}