public class LibraryTest {

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new LibraryBook("Clean Code", "Robert C. Martin", 2008));
        library.addBook(new LibraryBook("Effective Java", "Joshua Bloch", 2017));
        library.addBook(new LibraryBook("Refactoring: Improving the Design of Existing Code", "Martin Fowler", 2018));
        library.addBook(new LibraryBook("Building Microservices", "Sam Newman", 2021));

        System.out.println("\n--- Borrowing Books ---");
        library.borrowBook("Building Microservices");
        library.borrowBook("Clean Code");
        library.borrowBook("Building Microservices"); // Already borrowed

        System.out.println("\n--- Returning Books ---");
        library.returnBook("Building Microservices");
        library.returnBook("Effective Java"); // Not borrowed

        System.out.println("\n--- Display All Books ---");
        library.displayAllBooks();
    }
}