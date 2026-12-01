// Book.java

package made;

// import java.util.ArrayList;

import enums.BookStatus;

public class Book implements Comparable<Book> {
    private final String title;
    private final String author;
    private final int yearPubl;
    private final String genre;
    private final int id;
    private BookStatus status = BookStatus.AVAILABLE;
    private static int nextId = 0;
    private User whoWasLent = null;

    public Book(String title, String author, int yearPubl, String genre) {
        this.title = title;
        this.author = author;
        this.yearPubl = yearPubl;
        this.genre = genre;
        this.id = Book.nextId++;

    }

    public String getBookData() {
        return this.title + " (ID:" + this.id + "), by " + this.author + "\nYear: " + this.yearPubl + "\nGenre: "
                + this.genre;
    }

    public void loan(User reciever) {
        whoWasLent = reciever;
        this.status = BookStatus.LENT;
    }

    public void retrieve(){
        whoWasLent = null;
        this.status = BookStatus.AVAILABLE;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYearPubl() {
        return yearPubl;
    }

    public String getGenre() {
        return genre;
    }

    public int getId() {
        return id;
    }

    public BookStatus getStatus() {
        return status;
    }

    public User getWhoWasLent() {
        return whoWasLent;
    }

    @Override
    public int compareTo(Book another) {
        return Integer.compare(this.id, another.getId());
    }

    @Override
    public String toString() {
        return this.title + ", by " + this.author;
    }
}
