package org.addressbookapplication.controller;

import org.addressbookapplication.model.Book;
import org.addressbookapplication.model.BookRepositoryInt;
import org.addressbookapplication.view.BookView;

public class BookController {

    private final BookRepositoryInt repository;
    private final BookView view;
    private boolean running = true;

    public BookController(BookRepositoryInt repository, BookView view) {
        this.repository = repository;
        this.view = view;
    }

    public void start() {
        while (running) {
            view.showMenu();
            int choice = view.getChoice();
            handleChoice(choice);
        }
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 -> addBook();
            case 2 -> listBooks();
            case 3 -> deleteBook();
            case 4 -> exit();
            default -> view.showMessage("Invalid choice. Try again.");
        }
    }

    private void addBook() {
        Book book = view.getBookDetails();
        repository.addBook(book);
        view.showMessage("Book added successfully.");
    }

    private void listBooks() {
        view.showBooks(repository.getBook());
    }

    private void deleteBook() {
        String isbn = view.getIsbnForDeletion();
        repository.deleteBook(isbn);
        view.showMessage("Book deleted if ISBN existed.");
    }

    private void exit() {
        running = false;
        view.showMessage("Exit successful");
    }
}
