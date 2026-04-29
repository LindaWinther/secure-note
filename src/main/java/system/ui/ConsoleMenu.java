package system.ui;

import system.model.User;
import system.repository.NotesRepository;
import system.repository.UserRespository;
import system.service.AuthService;
import system.service.NoteService;

import java.util.List;
import java.util.Scanner;

import static system.democode.Encryptor.encryptString;

public class ConsoleMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private final AuthService authServ = new AuthService();
    private final NoteService noteServ = new NoteService();


    int activeUserID = -1;
    int noteID = -1;
    boolean isAdmin = false;
    String choiceS = null;
    int choiceI = -1;
    User currentUser = null;
    String note = null;


    // Meny
    String stringStart =
            ("\n --- Secure Note ---"
                    + "\n 1. Register new user"
                    + "\n 2. Login"
                    + "\n 3. Exit\n");

    public void start() {
        while (true) {
            System.out.print(stringStart);
            choiceI = readInt(" : ");

            switch (choiceI) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    return;
            }
        }
    }

    String stringUserMenu =
            ("\n --- Secure Note ---"
                    + "\n 1. New note"
                    + "\n 2. See notes"
                    + "\n 3. Settings"
                    + "\n 4. Logout"
                    + "\n ------------");
    String stringAdminMenu =
            ("\n --- Secure Note ---"
                    + "\n 1. New note"
                    + "\n 2. See notes"
                    + "\n 3. Settings"
                    + "\n --- Admin page ---"
                    + "\n 4. Show all users notes"
                    + "\n 5. Delete all notes"
                    + "\n 6. Logout"
                    + "\n ------------");

    public void userMenu() {
        while (true) {
            if (activeUserID > 0) {
                if (!isAdmin) {
                    System.out.println(stringUserMenu);
                }
                if (isAdmin) {
                    System.out.println(stringAdminMenu);
                }
                choiceI = readInt(" : ");
                switch (choiceI) {
                    case 1:
                        addNote();
                        break;
                    case 2:
                        noteID = showNotesID(choiceI);
                        if (noteID == -1) {
                            return;
                        }
                        readNote(noteID, choiceI);
                        notesMenu(noteID);
                        break;
                    case 3:
                        settingsMenu();
                        break;
                    case 4:
                        if (!isAdmin) {
                            return;
                        }
                        if (isAdmin) {
                            noteID = showNotesID(choiceI);
                            if (noteID == -1) {
                                return;
                            }
                            readNote(noteID, choiceI);
                            notesMenu(noteID);
                            break;
                        }
                    case 5:
                        if (isAdmin) {
                            deleteAllNoteAdmin(choiceI);
                            break;
                        }
                    case 6:
                        return;
                    default:
                        System.out.println(" FEl!!!!");
                        break;
                }
            }
        }
    }

    String stringNoteMenu =
            ("\n --- Secure Note  ---"
                    + "\n 1. Edit note"
                    + "\n 2. Delete notes");

    public void notesMenu(int noteID) {
        while (true) {
            System.out.println(stringNoteMenu);
            choiceI = readIntOrBack("Make your choice: ");
            switch (choiceI) {
                case 1:
                    editNote(noteID, choiceI);
                    break;
                case 2:
                    deleteNote(noteID, choiceI);
                    break;
                default:
                    System.out.println(" Invalid choice, please try again");
                    break;
            }
        }
    }

    String stringSettingsMenu =
            ("\n --- Secure Note  ---"
                    + "\n 1. Change username"
                    + "\n 2. Change password");

    public void settingsMenu() {
        while (true) {
            System.out.println(stringSettingsMenu);
            choiceI = readIntOrBack("Make your choiceS: ");
            switch (choiceI) {
                case 1:
                    System.out.println("Under construction...");
                    changeUsername();
                    break;
                case 2:
                    changePassword();
                    break;
            }
        }
    }

    // print
    public String userPrint() {
        String username = readNonEmptyString(" Enter username: ");
        return username;
    }

    public String passwordPrint() {
        String password = readNonEmptyString(" Enter password: ");
        password = encryptString(password);
        return password;
    }

    public static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
// inga specialtecken? regex?
            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }
            System.out.println(" Please enter a non-empty input!");
        }
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Please enter a valid number! ");
            }
        }
    }

    public int readIntOrBack(String prompt) {
        while (true) {
            System.out.print(" Press Enter to go back " + prompt);
            String input = scanner.nextLine();

            if (input.isBlank()) {
                return -1;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Please enter a valid number! ");
            }
        }
    }
    // user

    private void register() {
        String username = userPrint();
        String password = passwordPrint();

        boolean success = authServ.register(username, password);
        if (success) {
            System.out.println(" Register successful");
        } else {
            System.out.println(" Register failed");
        }
    }

    private void login() {
        String username = userPrint();
        String password = passwordPrint();

        User user = authServ.login(username, password);
        if (user != null) {
            activeUserID = user.getId();
            isAdmin = user.isAdmin();
            currentUser = user;
            System.out.println(" Login successful.\n Welcome " + username);
            userMenu();
        } else {
            System.out.println(" Login failed");
        }
    }

    private int showNotesID(int choiceI) {
        System.out.println(" Your notes.");

        List<Integer> listOfInt = noteServ.showNotesID(currentUser, choiceI);
        if (listOfInt.isEmpty()) {
            System.out.println(" No notes found");
        } else {
            System.out.println(" Notes found: " + listOfInt);
        }
        return readIntOrBack(" Chose a corresponding number:");
    }

    private boolean changePassword() {
        String oldPassword = readNonEmptyString(" Enter your old password: ");
        oldPassword = encryptString(oldPassword);
        String newPassword = readNonEmptyString(" Enter your new password: ");
        newPassword = encryptString(newPassword);

        boolean success = authServ.changePassword(currentUser, oldPassword, newPassword);
        if (success) {
            System.out.println(" Change successful");
            return true;
        } else {
            System.out.println(" Change failed");
            return false;
        }
    }

    private boolean changeUsername() {

        String username = readNonEmptyString(" Enter your new username: ");
        String password = readNonEmptyString(" Enter your password: ");
        password = encryptString(password);

        boolean success = authServ.changeUsername(currentUser, password, username);
        if (success) {
            System.out.println(" Change successful");
            return true;
        } else {
            System.out.println(" Change failed");
            return false;
        }
    }


    // note
    public void addNote() {
        note = ConsoleMenu.readNonEmptyString(" Enter note: ");

        if (noteServ.addNote(currentUser, note)) {
            System.out.println(" Note added successfully");
        } else {
            System.out.println(" Note add failed");
        }
    }

    private void readNote(int noteId, int choiceI) {
        note = noteServ.readNote(currentUser, noteId, choiceI);
        if (note == null) {
           System.out.println( " Note read failed");
        } else {
            System.out.println(note);
        }
    }

    private void editNote(int noteID, int choiceI) {
        String editedNote = readNonEmptyString(" Enter edited note: ");
        boolean success = noteServ.editNote(currentUser, noteID, editedNote, choiceI);

        if (success) {
            System.out.println(" Note " + note + " edit successfully");
        } else {
            System.out.println(" Note edit failed");
        }
    }

    private void deleteNote(int noteID, int choiceI) {
        boolean success = noteServ.deleteNote(currentUser, noteID, choiceI);

        if (success) {
            System.out.println(" Note " + note + " deleted");
        } else {
            System.out.println(" Note delete failed");
        }
    }

    private void deleteAllNoteAdmin(int choiceI) {
        System.out.println(" Are you sure you want to delete all notes from this app?\n y/n?");
        choiceS = readNonEmptyString("Make your choiceS: ");
        boolean success = false;
        switch (choiceS) {
            case "y":
                System.out.println("Are you really sure?");
                String choice2 = scanner.nextLine();
                if (choice2.equals("y")) {
                    success = noteServ.deleteNote(currentUser, noteID, choiceI);
                }
                break;
            case "n":
                return;
        }
        if (success) {
            System.out.println(" All notes deleted");
        } else {
            System.out.println(" Note delete failed");
        }
    }


}
