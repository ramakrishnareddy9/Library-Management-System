package org.addressbookapplication.controller;

public interface BookControllerInt {
    void start();
    void handleChoice(int choice);
    void handleChoice(String isbn);
    void addBook();
    void listBooks();
    void deleteBook();
    void exit();
}
