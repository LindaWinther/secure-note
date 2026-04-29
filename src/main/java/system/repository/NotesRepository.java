package system.repository;

import system.config.DatabaseConnection;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotesRepository {
    int count = 0;
    List<Integer> listofID = new ArrayList<>();

    public boolean saveNote(int userID, String note) {
        String sql = "INSERT INTO notes (userID, note) VALUES (?, ? )";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userID);
            statement.setString(2, note);

            int rows = statement.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Integer> getListOfNoteID(int activeUser) {
        String sql = "SELECT id FROM notes WHERE userID = ?";
        listofID.clear();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, activeUser);
            ResultSet resultSet = statement.executeQuery();
            int noteID;
            try {
                while (resultSet.next()) {
                    noteID = resultSet.getInt("id");
                    listofID.add(noteID);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listofID;
    }


    public boolean readNote(int activeUser, int noteID) {
        String sql = " SELECT note FROM notes WHERE userID = ? AND id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, activeUser);
            statement.setInt(2, noteID);
            ResultSet resultSet = statement.executeQuery();
            String noteText;

            if (resultSet.next()) {
                noteText = resultSet.getString("note");

                System.out.println(noteText);
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean editNote(String editNote, int activeUser, int noteID) {
        String sql = "UPDATE notes SET note = ? WHERE id = ? AND userID = ? ";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, editNote);
            statement.setInt(2, noteID);
            statement.setInt(3, activeUser);
            int rows = statement.executeUpdate();

            if (rows > 0) {
//                System.out.println("Note " + noteID + " edited successfully");
                return true;
            }
//            System.out.println("Unexpected error!");
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteNote(int activeUser, int noteID) {
        String sql = " DELETE FROM notes WHERE id = ? AND userID = ? or ? = true";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {


            statement.setInt(1, noteID);
            statement.setInt(2, activeUser);
//            statement.setBoolean(3, "ADMIN");


            int rows = statement.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    /* ---- ADMIN ---- */

    public List<Integer> getListOfAllNoteID() {
        String sql = "SELECT id FROM notes";
        listofID.clear();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            ResultSet resultSet = statement.executeQuery();
            int noteID;
            try {
                while (resultSet.next()) {
                    noteID = resultSet.getInt("id");
                    listofID.add(noteID);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listofID;
    }

    public boolean readNoteAdmin(int noteID) {
        String sql = " SELECT note FROM notes WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

//            statement.setInt(1, activeUser);
            statement.setInt(1, noteID);
            ResultSet resultSet = statement.executeQuery();
            String noteText;

            if (resultSet.next()) {
                noteText = resultSet.getString("note");

                System.out.println(noteText);
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean editNoteAdmin(String editNote, int noteID) {
        String sql = "UPDATE notes SET note = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, editNote);
//            statement.setInt(2, activeUser);
            statement.setInt(2, noteID);
            int rows = statement.executeUpdate();

            if (rows > 0) {
//                System.out.println("Note " + noteID + " edited successfully");
                return true;
            }
//            System.out.println("Unexpected error!");
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteNoteAdmin(int noteID) {
        String sql = " DELETE FROM notes WHERE  id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {


            statement.setInt(1, noteID);
            int rows = statement.executeUpdate();

            if (rows > 0) {
//                System.out.println("Note " + noteID + " deleted");
                return true;
            }
//            System.out.println("Unexpected error!");
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteAllNoteAdmin() {
        String sql = " DELETE FROM notes";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            int rows = statement.executeUpdate();

            if (rows > 0) {
//                System.out.println("Note " + noteID + " deleted");
                return true;
            }
//            System.out.println("Unexpected error!");
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}