import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryBook> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(LibraryBook book) {
        books.add(book);
        System.out.println(book.getTitle() + " added to library.");
    }
    public void borrowBook(String title) {
        for (LibraryBook book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.borrowBook();
                return;
            }
        }
        System.out.println("Book titled \"" + title + "\" not found.");
    }
    public void returnBook(String title) {
        for (LibraryBook book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.returnBook();
                return;
            }
        }
        System.out.println("Book titled \"" + title + "\" not found.");
    }
    public void displayAllBooks() {
        for (LibraryBook book : books) {
            book.displayInfo();
        }
    }
    
}