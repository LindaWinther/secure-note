package system.service;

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
        if (userRespository.getID(username)>0) {
            System.out.println("Username is already taken");
            return false;
        }
        return userRespository.saveUser(username, password, "USER");
    }

    public boolean login(String username, String password) {
        if (username == null || username.isBlank()) {
            System.out.println("Username is blank");
            return false;
        }
        if (password == null || password.isBlank()) {
            System.out.println("Password is blank");
            return false;
        }
        return userRespository.login(username, password );
    }

}
