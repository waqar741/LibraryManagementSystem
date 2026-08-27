package controller;

import doa.BookDAO;

public class DeleteBookController {
    private BookDAO bookDAO;

    public DeleteBookController(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    public void deleteBook(int bookId) {
        // Code to delete book
        bookDAO.deleteBook(bookId);
    }
}