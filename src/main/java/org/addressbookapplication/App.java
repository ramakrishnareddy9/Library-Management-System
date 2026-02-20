package org.addressbookapplication;

import org.addressbookapplication.controller.BookController;
import org.addressbookapplication.model.BookRepository;
import org.addressbookapplication.model.BookRepositoryInt;
import org.addressbookapplication.view.BookView;
import org.addressbookapplication.view.BookViewImp;

public class App {
    public static void main(String[] args) {
        BookRepositoryInt repository = new BookRepository();
        BookView view = new BookViewImp();
        BookController controller = new BookController(repository, view);
        controller.start();
    }
}