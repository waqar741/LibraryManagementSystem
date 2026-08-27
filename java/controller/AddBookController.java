package controller;

import doa.BookDAO;
import model.Book;

public class AddBookController {
    private BookDAO bookDAO;

    public AddBookController(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    public void addBook(String title, String author) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        bookDAO.addBook(book);
    }
}