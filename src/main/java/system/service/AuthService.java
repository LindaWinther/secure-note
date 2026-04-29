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

    public boolean changeUsername(User currentUser, String password, String username) {
        if (username == null || username.isBlank()) {
            return false;
        }
        if (userRespository.findAllUsers().contains(username)) {
            System.out.println("Username is already taken");
            return false;
        }
        if (!userRespository.checkPassword(currentUser.getUsername(), password)) {
            return false;
        } else {
            return userRespository.changeUsername(currentUser.getId(), password, username);
        }
    }

    public boolean changePassword(User currentUser, String oldPassword, String newPassword) {
        if (oldPassword == null || oldPassword.isBlank()) {
            return false;
        }
        if (newPassword == null || newPassword.isBlank()) {
            return false;
        }
        if (!userRespository.checkPassword(currentUser.getUsername(), oldPassword)) {
            return false;
        }
        else{
            return userRespository.changePassword(currentUser.getId(), oldPassword, newPassword);
        }
    }


}
