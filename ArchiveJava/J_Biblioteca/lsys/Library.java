// Library.java

package lsys;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.NoSuchElementException;

import enums.BookStatus;
import helpers.Input;
import made.Book;
import made.User;

public class Library {
    private static ArrayList<User> userList = new ArrayList<>(Arrays.asList(
            new User("Samara", "Sam@debian.com")));
    private static ArrayList<Book> bookList = new ArrayList<>(Arrays.asList(
            new Book("The C programming language", "Brian Kernighan & Dennis Ritchie", 1988, "Sciences"),
            new Book("Claus and Lucas", "Ágota Kristóf", 1992, "Drama")));
    private static ArrayList<Loan> loanList = new ArrayList<>();
    private static ArrayList<Loan> loanHistory = new ArrayList<>();

    public static void addUser() {
        String username = "";
        String mail = "";
        try {
            do {
                System.out.print("Input an username: ");
                username = Input.sc.nextLine();
                if (username.equals("")) {
                    System.out.println("Please make sure to enter a username.");
                }
            } while (username.isBlank());
            do {
                System.out.print("Input an electronic mail adress: ");
                mail = Input.sc.nextLine();
                if (mail.equals("")) {
                    System.out.println("Please make sure to enter an email.");
                }
            } while (mail.isBlank());
            userList.add(new User(username, mail));
        } catch (NoSuchElementException e) {
            System.out.println("Error!" + e);
        }

    }

    public static void addBook() {
        String name = "";
        String author = "";
        Integer yPubl = null;
        String gre = "";
        do {
            System.out.print("Enter the book's name: ");
            name = Input.sc.nextLine();

            if (name.isBlank()) {
                System.out.println("Please enter a valid String.");
            }
        } while (name.isBlank());
        do {
            System.out.print("Enter the book's author: ");
            author = Input.sc.nextLine();

            if (author.isBlank()) {
                System.out.println("Please enter a valid String.");
            }
        } while (author.isBlank());

        while (true) {
            System.out.print("Enter the year book was published: ");
            if (Input.sc.hasNextInt()) {
                yPubl = Input.sc.nextInt();
                break;
            } else {
                System.out.println("Please input a valid number.");
                Input.sc.next();
            }
        }

        Input.sc.nextLine();
        do {
            System.out.print("Enter the book's genre: ");
            gre = Input.sc.nextLine();

            if (gre.isBlank()) {
                System.out.println("Please enter a valid genre.");
            }
        } while (gre.isBlank());

        bookList.add(new Book(name, author, yPubl, gre));
        System.out.println(bookList);

    }

    public static void sortBooks() {
        int choice = 0;
        System.out.println("Would you like to sort by name or by ID?");
        System.out.println("1: By Name · 2: By ID · 3: Abort this");

        while (true) {
            System.out.print("Your input: ");
            if (Input.sc.hasNextInt()) {
                choice = Input.sc.nextInt();
                if (choice < 1 || choice > 3) {
                    System.out.println("Please input a valid integer number.");
                    Input.sc.nextLine();
                } else {
                    Input.sc.nextLine();
                    break;
                }
            } else {
                System.out.println("Please input a valid integer number.");
                Input.sc.nextLine();
            }
        }

        switch (choice) {
            case 1:
                Comparator<Book> c = new Comparator<Book>() {
                    @Override
                    public int compare(Book thisBook, Book that) {
                        return thisBook.getTitle().compareTo(that.getTitle());
                    }
                };

                bookList.sort(c);
                System.out.println(bookList);
                break;
            case 2:
                Collections.sort(bookList);
                System.out.println(bookList);
                break;
            default:
                break;
        }

    }

    public static void displayBooks() {
        int choice = 0;
        System.out.println("Would you like to display all books or only the aviable ones?");
        System.out.println("1: All Books · 2: Only aviable ones · 3: Abort this");

        while (true) {
            System.out.print("Your input: ");
            if (Input.sc.hasNextInt()) {
                choice = Input.sc.nextInt();
                if (choice < 1 || choice > 3) {
                    System.out.println("Please input a valid integer number.");
                    Input.sc.nextLine();
                } else {
                    Input.sc.nextLine();
                    break;
                }
            } else {
                System.out.println("Please input a valid integer number.");
                Input.sc.nextLine();
            }
        }

        switch (choice) {
            case 1:
                for (Book book : bookList) {
                    System.out.println(book + ", status " + book.getStatus());
                }
                break;

            case 2:
                for (Book book : bookList) {
                    // bookList.get(1).setStatus(BookStatus.LENT);
                    if (book.getStatus() == BookStatus.AVAILABLE) {
                        System.out.println(book);
                    }
                }
                break;

            default:
                break;
        }

    }

    public static void lookUpBook() {
        int choice = 0;
        System.out.println("1: By name · 2: By its ID · 3: Abort this");

        while (true) {
            System.out.print("Your input: ");
            if (Input.sc.hasNextInt()) {
                choice = Input.sc.nextInt();
                if (choice < 1 || choice > 3) {
                    System.out.println("Please input a valid integer number.");
                    Input.sc.nextLine();
                } else {
                    break;
                }
            } else {
                System.out.println("Please input a valid integer number.");
                Input.sc.nextLine();
            }
        }

        int id = 0;
        String nameSearchedfor = "";
        switch (choice) {
            case 1:
                Input.sc.nextLine();
                System.out.println("Input the name of the book you want to look for");
                System.out.print("Input: ");
                nameSearchedfor = Input.sc.nextLine();
                boolean wasFound = false;
                for (Book book : bookList) {
                    if (book.getTitle().equalsIgnoreCase(nameSearchedfor.trim())) {
                        System.out.println(
                                "Found a match at ID " + book.getId() + ", whose status is " + book.getStatus());
                        wasFound = true;
                        break;
                    }
                }
                if (!wasFound) {
                    System.out.println("Found no matches.");
                }

                break;
            case 2:
                while (true) {
                    System.out.println("Input your ID");
                    System.out.println("ID: ");
                    if (Input.sc.hasNextInt()) {
                        id = Input.sc.nextInt();
                        boolean wasItFound = false;
                        for (Book book : bookList) {
                            if (book.getId() == id) {
                                System.out.println("Found book " + book);
                                wasItFound = true;
                                break;
                            }
                        }
                        if (!wasItFound) {
                            System.out.println("Found no matches.");
                        }
                        break;
                    } else {
                        System.out.println("Please input a valid integer number.");
                        Input.sc.nextLine();
                    }
                }
            default:
                break;
        }

    }

    public static void loanAnUser() {
        System.out.println("Input the book you want to loan.");
        System.out.print("Book: ");
        String bookChosenTitle = Input.sc.nextLine();
        Book bookChosen = null;

        boolean isThereABookLikeThat = false;
        for (Book book : bookList) {
            if (book.getTitle().equalsIgnoreCase(bookChosenTitle.trim())) {
                bookChosen = book;
                isThereABookLikeThat = true;
                break;
            }
        }

        if (!isThereABookLikeThat) {
            System.out.println("No book with that title was found.");
            return;
        } else if (bookChosen.getStatus() == BookStatus.LENT) {
            System.out.println("This book is being currently lent.");
            return;
        }

        System.out.println("Input the user you want to give a loan.");
        System.out.print("User: ");
        String userName = Input.sc.nextLine();
        boolean isThereAnUserLikeThat = false;
        for (User user : userList) {
            if (user.getName().equalsIgnoreCase(userName.trim())) {
                user.addToLoanList(bookChosen);
                isThereAnUserLikeThat = true;
                loanList.add(new Loan(bookChosen.getTitle(), user.getName(), LocalDate.now().toString()));
                loanHistory.add(loanList.getLast());
                System.out.println(loanList);
                bookChosen.loan(user);
                break;
            }
        }
        if (!isThereAnUserLikeThat) {
            System.out.println("No user with that name was found.");
            return;
        }

    }

    public static void displayLoans() {
        for (Loan loan : loanList) {
            System.out.println(loan);
        }
    }

    public static void displayLoanHistory() {
        for (Loan loan : loanHistory) {
            System.out.println(loan);
        }
    }

    public static void returnBook() {
        System.out.println("What book would you wish to return?");
        System.out.print("Book: ");
        String bookie = Input.sc.nextLine();
        boolean wasItFound = false;

        for (Book book : bookList) {
            if (book.getTitle().equalsIgnoreCase(bookie.trim())) {
                book.getWhoWasLent().getLoanList().remove(book);
                book.retrieve();
                wasItFound = true;
            }
        }

        if (!wasItFound) {
            System.out.println("No book title matches the input.");
        }
    }

    public static void displayUserLoans() {
        for (User user : userList) {
            System.out.println(user);
            for (Book book : user.getLoanList()) {
                System.out.println(book);
            }
        }
    }

}
