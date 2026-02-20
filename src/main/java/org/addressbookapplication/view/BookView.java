package org.addressbookapplication.view;

import org.addressbookapplication.model.Book;

import java.util.List;

public interface BookView {
    void showMenu();
    int getChoice();
    Book getBookDetails();
    String getIsbnForDeletion();
    void showBooks(List<Book> books);
    void showMessage(String message);

}
