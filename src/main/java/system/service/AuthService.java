package system.service;

import system.repository.UserRespository;

public class AuthService {

    private final UserRespository userRespository = new UserRespository();

    public boolean register(String username, String password) {
        if (username == null || password.isBlank()) {
            System.out.println("Username is blank");
            return false;
        }
        if (password == null || password.isBlank()) {
            System.out.println("Password is blank");
            return false;
        }
        return userRespository.saveUser(username, password, "USER");
    }


}
