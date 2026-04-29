package system.repository;

import system.config.DatabaseConnection;
import system.democode.EncryptorFinal;
import system.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class UserRespository {
    List<String> listOfUsernames = new ArrayList<>();

    public boolean saveUser(String username, String password, String role) {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, role);

            int rows = statement.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean checkPassword(String username, String password) {
        String sql = "SELECT password from users WHERE username = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, username);
            ResultSet rs = statement.executeQuery();
            String sqlPassword = null;

            if (rs.next()) {
                sqlPassword = rs.getString("password");
            }
            return sqlPassword != null && sqlPassword.equals(password);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean changeUsername(int id, String password, String newUsername) {
        String sql = "UPDATE users SET username = ? WHERE Id = ? and password = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, newUsername);
            statement.setInt(2, id);
            statement.setString(3, password);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean changePassword(int id, String oldPassword, String newPassword) {
        String sql = "UPDATE users SET password = ? WHERE Id = ? and password = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, newPassword);
            statement.setInt(2, id);
            statement.setString(3, oldPassword);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public User findUser(String username) {
        String sql = "SELECT id, username, role FROM users WHERE username = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, username);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("username");
                String role = rs.getString("role");
                return new User(id, name, role);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> findAllUsers() {
        String sql = "SELECT username FROM users";
        listOfUsernames.clear();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            ResultSet resultSet = statement.executeQuery();
            String usernames;
            try {
                while (resultSet.next()) {
                    usernames = resultSet.getString("username");
                    listOfUsernames.add(usernames);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listOfUsernames;
    }
}
