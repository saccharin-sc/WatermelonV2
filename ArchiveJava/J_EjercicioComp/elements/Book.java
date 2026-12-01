//Book.java

package elements;

public class Book implements Comparable<Book> {
    private String title;
    private String author;
    private int publishedYear;
    private int pages;

    public Book(String title, String author, int publishedYear, int pages) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return this.title + ", por " + this.author + ". Publicado en "
                + this.publishedYear + ", tiene " + this.pages + ".";
    }

    @Override 
    public int compareTo(Book another){
        return Integer.compare(this.publishedYear, another.publishedYear);
    }
}
