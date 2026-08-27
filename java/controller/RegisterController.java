package controller;

import doa.UserDAO;
import model.User;


public class RegisterController {
    private UserDAO userDAO;

    public RegisterController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public void registerUser(String username, String password, String email, String name) {
        // Code to register user
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setName(name);
        userDAO.addUser(user);
    }
}
