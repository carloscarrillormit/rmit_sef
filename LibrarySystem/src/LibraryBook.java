
public class LibraryBook {

    private String title;
    private String author;
    private int yearPublished;
    private boolean isBorrowed;
    private int timesBorrowed;

    public LibraryBook(String title, String author, int yearPublished) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.isBorrowed = false;
        this.timesBorrowed = 0;
    }
    public void borrowBook() {
        if (!isBorrowed) {
            isBorrowed = true;
            timesBorrowed++;
            System.out.println(title + " borrowed successfully.");
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }

    public void returnBook() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println(title + " returned.");
        } else {
            System.out.println(title + " was not borrowed.");
        }
    }

    public void displayInfo() {
        String status = isBorrowed ? "Borrowed" : "Available";
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + yearPublished);
        System.out.println("Status: " + status);
        System.out.println("Times Borrowed: " + timesBorrowed);
        System.out.println();
    }

    @Override
    public String toString() {
        String status = isBorrowed ? "Borrowed" : "Available";
        return title + " (" + yearPublished + ") - " + status + " - Borrowed " + timesBorrowed + " times";
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTimesBorrowed() {
        return timesBorrowed;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }
}