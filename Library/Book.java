package Library;

public class Book {
    String title;
    String author;
    boolean isBorrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    void borrow() {
        if (isBorrowed) {
            System.out.println(title + " is already borrowed.");
        } else {
            isBorrowed = true;
            System.out.println(title + " has been borrowed.");
        }
    }

    void returnBook() {
        isBorrowed = false;
        System.out.println(title + " has been returned.");
    }

    void display() {
        System.out.println(title + " by " + author + (isBorrowed ? " [Borrowed]" : " [Available]"));
    }
}