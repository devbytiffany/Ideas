package Library;

public class MainLibrary {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("1984", "George Orwell"));
        library.addBook(new Book("Clean Code", "Robert Martin"));

        library.showAllBooks();

        Book found = library.findBook("1984");
        if (found != null) {
            found.borrow();
        }

        library.showAllBooks();
    }
}