import model.Book;
package controller;

import doa.BookDAO;

public class UpdateBookController {
    private BookDAO bookDAO;

    public UpdateBookController(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    public void updateBook(int bookId, String title, String author) {
        // Code to update book
        Book book = new Book(bookId, title, author);
        bookDAO.updateBook(book);
    }
}