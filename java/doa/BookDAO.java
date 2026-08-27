package dao;
import db.DatabaseConnection;
import model.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public boolean addBook(Book book) {
        return addBook(book.getTitle(), book.getAuthor());
    }

    public boolean updateBook(Book book) {
        return updateBook(book.getId(), book.getTitle(), book.getAuthor());
    }

    public boolean addBook(String title, String author) {
        String sql = "INSERT INTO library (title, author) VALUES (?, ?)";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, title);
            statement.setString(2, author);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {
            exception.printStackTrace();
            return false;
        }
    }

    public List<String[]> getAllBooks() {
        List<String[]> books = new ArrayList<>();

        String sql = "SELECT id, title, author FROM library";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                String[] book = {
                    String.valueOf(resultSet.getInt("id")),
                    resultSet.getString("title"),
                    resultSet.getString("author")
                };

                books.add(book);
            }

        } catch (SQLException exception) {
            exception.printStackTrace();
        }

        return books;
    }

    public boolean updateBook(int id, String title, String author) {
        String sql =
                "UPDATE library SET title = ?, author = ? WHERE id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, title);
            statement.setString(2, author);
            statement.setInt(3, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {
            exception.printStackTrace();
            return false;
        }
    }

    public boolean deleteBook(int id) {
        String sql = "DELETE FROM library WHERE id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {
            exception.printStackTrace();
            return false;
        }
    }
}