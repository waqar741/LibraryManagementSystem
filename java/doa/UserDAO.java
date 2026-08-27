package doa;
import db.DatabaseConnection;
import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public boolean addUser(User user) {
        return addUser(user.getUsername(), user.getPassword(), user.getEmail(), user.getName());
    }

    public User getUserByUsername(String username) {
        String sql = "SELECT username, email, password, name FROM users WHERE username = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, username);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new User(
                        resultSet.getString("username"),
                        resultSet.getString("email"),
                        resultSet.getString("password"),
                        resultSet.getString("name")
                    );
                }
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }

        return null;
    }

    public boolean addUser(String username, String password, String email, String name) {
        String sql = "INSERT INTO users (username, password, email, name) VALUES (?, ?, ?, ?)";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, email);
            statement.setString(4, name);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {
            exception.printStackTrace();
            return false;
        }
    }

    public List<String[]> getAllUsers() {
        List<String[]> users = new ArrayList<>();

        String sql = "SELECT id, username, email, name FROM users";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                String[] user = {
                    String.valueOf(resultSet.getInt("id")),
                    resultSet.getString("username"),
                    resultSet.getString("email"),
                    resultSet.getString("name")
                };

                users.add(user);
            }

        } catch (SQLException exception) {
            exception.printStackTrace();
        }

        return users;
    }
}