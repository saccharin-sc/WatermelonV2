//Main.java

import helpers.Input;
import lsys.Library;

public class Main {

    public static void main(String[] args) {

        int choice = 0;
        do {
            System.out.println("::::: ZONE 2 LIBRARY SYSTEM :::::");
            System.out.println("Input your action");
            System.out.println("1: Add an user");
            System.out.println("2: Add a book");
            System.out.println("3: Loan a book");
            System.out.println("4: Return a book");
            System.out.println("5: Check books");
            System.out.println("6: Check active loans");
            System.out.println("7: Check loan history");
            System.out.println("8: Check user loans");
            System.out.println("0: End the program");

            while (true) {
                if (Input.sc.hasNextInt()) {
                    choice = Input.sc.nextInt();
                    if (choice < 9 && choice >= 0) {
                        Input.sc.nextLine();
                        break;
                    } else {
                        System.out.println("Enter a valid integer number.");
                    }
                } else {
                    System.out.println("Enter a valid integer number.");
                }
            }

            switch (choice) {
                case 1:
                    Library.addUser();
                    break;
                case 2:
                    Library.addBook();
                    break;
                case 3:
                    Library.loanAnUser();
                    break;
                case 4:
                    Library.returnBook();
                    break;
                case 5:
                    Library.displayBooks();
                    break;
                case 6:
                    Library.displayLoans();
                    break;
                case 7:
                    Library.displayLoanHistory();
                    break;
                case 8:
                    Library.displayUserLoans();
                    break;
                default:
                    break;
            }
        } while (choice != 0);

        Input.sc.close();
    }
}
