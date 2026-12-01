// Main.java

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

import elements.Book;

public class Main {
    public static void main(String[] args) {

        ArrayList<Book> lista = new ArrayList<>(
            Arrays.asList(
                new Book("El hobbit", "Tolkien", 1937, 310),
                new Book("Dune", "Frank Herbert", 1965, 688),
                new Book("1984", "George Orwell", 1949, 320),
                new Book("Fundación", "Isaac Asimov", 1951, 256),
                new Book("Drácula", "Brahm Stoker", 1897, 418)
            )
        );

        Comparator<Book> comparatorA = new Comparator<Book>() {
            @Override
            public int compare(Book bookThis, Book bookThat){
                return bookThis.getTitle().compareTo(bookThat.getTitle());
            }
        };

        Comparator<Book> comparatorB = new Comparator<Book>() {
            @Override
            public int compare(Book bookThis, Book bookThat){
                return Integer.compare(bookThis.getPages(), bookThat.getPages());
            }
        };

        System.out.println("Sin ordenar --------");
        for (Book book : lista) {
            System.out.println(book);
        }

        System.out.println("Con comparable --------");
        Collections.sort(lista);
        for (Book book : lista) {
            System.out.println(book);
        }

        System.out.println("Con comparator A --------");
        lista.sort(comparatorA);
        for (Book book : lista) {
            System.out.println(book);
        }

        System.out.println("Con comparator B --------");
        lista.sort(comparatorB);
        for (Book book : lista) {
            System.out.println(book);
        }
    }
}