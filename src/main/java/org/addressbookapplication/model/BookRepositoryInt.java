package org.addressbookapplication.model;

import java.util.List;

public interface BookRepositoryInt {
    void addBook(Book book);
    List<Book> getBook();
    int getCounter();
    void deleteBook(String isbn);
}
