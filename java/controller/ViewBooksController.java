package controller;

import doa.BookDAO;
import java.util.List;

public class ViewBooksController {
    private BookDAO bookDAO;

    public ViewBooksController(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    public List<String[]> getBooks() {
        return bookDAO.getAllBooks();
    }
}