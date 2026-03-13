import java.util.ArrayList;
import java.util.Scanner;

public class Methods {

    public static void addBook(String option2,Scanner input,ArrayList<String> books,ArrayList<String> author) {
        System.out.println("\nName of the new book: \n");
        option2 = input.nextLine();

        if (option2.isEmpty()) {
            System.out.println("Required field!");
            return;
        }

        if (books.contains(option2)) {
            System.out.println("Book already exists!");
            return;
        }
        books.add(option2);

        System.out.println("\nName of the new author: \n");
        option2 = input.nextLine();

        if (option2.isEmpty()) {
            System.out.println("Required field!");
            return;
        }
        author.add(option2);

        System.out.println("Successful");
    }

    public static void searchBook(String option2,Scanner input,int count,String nA, ArrayList<String> books, ArrayList<String> author) {

        if (books.isEmpty()) {
            System.out.println("\n No books to list...\n");
            return;
        }

        System.out.println("\nBook name : \n");
        option2 = input.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            nA = books.get(i);
            if (option2.equals(nA)) {
                System.out.println("Successful, Book: " + nA);
                nA = author.get(i);
                System.out.println("Author: " + nA);
                found = true;
            }
        }
        if (!found) {
            System.out.println("\n No books to show, returning to the menu...\n");
        }
    }

    public static void removeBook(String option2,Scanner input,int count,String nA, ArrayList<String> books) {

        if (books.isEmpty()) {
            System.out.println("\n No book to remove...\n");
            return;
        }

        System.out.println("\nBook name : \n");
        option2 = input.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            nA = books.get(i);
            if (option2.equals(nA)) {
                books.remove(nA);
                System.out.println("Removed");
                found = true;

                break;
            }
        }
        if (!found) {
            System.out.println("\n No books to remove, returning to the menu...\n");
        }
    }


    public static void listAllBooks(int count,String nA, ArrayList<String> books, ArrayList<String> author) {

        if (books.isEmpty()) {
            System.out.println("\n No book to show, returning to the menu...\n");
            return;
        }

        for (int i = 0; i < count; i++) {
            nA = books.get(i);
            System.out.println("Book :" + nA);

            nA = author.get(i);
            System.out.println("Author : " + nA + "\n");
        }
    }
}