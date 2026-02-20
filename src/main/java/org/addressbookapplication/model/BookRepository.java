package org.addressbookapplication.model;

import java.util.ArrayList;
import java.util.List;

public class BookRepository implements BookRepositoryInt{
    private final List<Book> books = new ArrayList();
    private int counter = 0;

    @Override
    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public List<Book> getBook() {
        return books;
    }

    @Override
    public int getCounter() {
        return counter;
    }

    @Override
    public void deleteBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
    }

}
