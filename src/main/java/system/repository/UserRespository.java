package system.repository;

import system.config.DatabaseConnection;
import system.democode.EncryptorFinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class UserRespository {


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

    public boolean login(String username, String password) {
        String sql = "SELECT password from users WHERE username = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, username);
            ResultSet rs = statement.executeQuery();
            String sqlPassword = null;

            if (rs.next()) {
                sqlPassword = rs.getString("password");
            }
            if (sqlPassword != null && sqlPassword.equals(password)) {
//                System.out.println("Login successful" + username);
                return true;
            } else {
//                System.out.println("Login failed");
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int getID(String username) {
        String sql = "SELECT Id from secure_notes.users WHERE username = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, username);
            ResultSet rs = statement.executeQuery();
            int sqlID = -1;

            if (rs.next()) {
                sqlID = rs.getInt("Id");
                return sqlID;
            } else {
//                System.out.println("Login failed");
                return -1;
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean getAdmin(String username) {
        String sql = "SELECT Id from secure_notes.users WHERE username = ? and role = ? ";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement statement = c.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, "ADMIN");

            ResultSet rs = statement.executeQuery();


            if (rs.next()) {
                System.out.println("Admin");
                return true;
            } else {
                System.out.println("not admin");
                return false;
            }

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
                System.out.println("Changed username");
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
                System.out.println("Changed Password");
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
