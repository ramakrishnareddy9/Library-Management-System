package org.addressbookapplication.view;

import org.addressbookapplication.model.Book;
import java.util.List;
import java.util.Scanner;

public class BookViewImp implements BookView {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void showMenu() {
        System.out.println("1. Add Book");
        System.out.println("2. List Books");
        System.out.println("3. Delete Book");
        System.out.println("4. Exit");
    }

    @Override
    public int getChoice() {
        System.out.print("Enter choice: ");
        return scanner.nextInt();
    }

    @Override
    public Book getBookDetails() {
        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Publisher: ");
        String publisher = scanner.nextLine();

        return new Book(title, author, isbn, publisher);
    }

    @Override
    public String getIsbnForDeletion() {
        scanner.nextLine();
        System.out.print("Enter ISBN to delete: ");
        return scanner.nextLine();
    }

    @Override
    public void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        books.forEach(System.out::println);
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}
