package system.service;

import system.model.User;
import system.repository.UserRespository;

public class AuthService {

    private final UserRespository userRespository = new UserRespository();

    public boolean register(String username, String password) {

        if (username == null || username.isBlank()) {
            System.out.println("Username is blank");
            return false;
        }
        if (password == null || password.isBlank()) {
            System.out.println("Password is blank");
            return false;
        }
        if (userRespository.findAllUsers().contains(username)) {
            System.out.println("Username is already taken");
            return false;
        }
        return userRespository.saveUser(username, password, "USER");
    }

    public User login(String username, String password) {

        if (username == null || username.isBlank()) {
            System.out.println("Username is blank");
            return null;
        }
        if (password == null || password.isBlank()) {
            System.out.println("Password is blank");
            return null;
        }

        User user = userRespository.findUser(username);
        if (user == null) {
            return null;
        }
        if (!userRespository.checkPassword(username, password)) {
            return null;
        }

        return user;
    }

}
