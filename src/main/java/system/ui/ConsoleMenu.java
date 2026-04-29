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
    private final UserRespository userRepo = new UserRespository();
    private final NotesRepository notesRepo = new NotesRepository();



    int activeUserID = -1;
    String activeUserName = null;
    int noteID = -1;
    boolean isAdmin = false;
    boolean adminMode = false;
    String role = null;
    String choiceS = null;
    int choiceI = -1;
    User currentUser = null;
    String note = null;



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
                        readNote(noteID);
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
//                            noteID = showAllNotesID();
                            if (noteID == -1) {
                                return;
                            }
                            readNoteAdmin(noteID);
                            notesMenuAdmin(noteID);
                            break;
                        }
                    case 5:
                        if (isAdmin) {
                            deleteAllNoteAdmin();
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
                    editNote(noteID);
                    break;
                case 2:
                    deleteNote(noteID);
                    break;
                default:
                    System.out.println(" Invalid choice, please try again");
                    break;
            }
        }
    }

    public void notesMenuAdmin(int noteID) {
        while (true) {
            System.out.println(stringNoteMenu);
            choiceI = readIntOrBack(": ");
            switch (choiceI) {
                case 1:
                    editNoteAdmin(noteID);
                    break;
                case 2:
                    deleteNoteAdmin(noteID);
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
                    changeUsername(activeUserID);
                    break;
                case 2:
                    changePassword(activeUserID);
                    break;
            }
        }
    }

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
            }catch (NumberFormatException e) {
                System.out.println(" Please enter a valid number! ");
            }
        }
    }

    public int readIntOrBack(String prompt) {
        while (true) {
            System.out.print(" Press Enter to go back " + prompt );
            String input = scanner.nextLine();

            if (input.isBlank()) {
                return -1;
            }
            try {
                return Integer.parseInt(input);
            }catch (NumberFormatException e) {
                System.out.println(" Please enter a valid number! ");
            }
        }
    }



// --------------------------------- //
    // Klar!!!

    public void addNote() {
        note = ConsoleMenu.readNonEmptyString(" Enter note: ");

        if (noteServ.addNote(currentUser, note)) {
            System.out.println(" Note added successfully");
        } else {
            System.out.println(" Note add failed");
        }
    }


    // ---------------------------------- //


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

        List <Integer> listOfInt = noteServ.showNotesID(currentUser, choiceI);
        if (listOfInt.isEmpty()) {
            System.out.println(" No notes found");
        } else {
            System.out.println(" Notes found: " + listOfInt);
        }
        return readIntOrBack(" Chose a corresponding number:");
    }


    // ---------------------- //



    private void readNoteAdmin(int note) {
        boolean success = notesRepo.readNoteAdmin(note);

        if (success) {
            System.out.println(" Note read successfully");
        } else {
            System.out.println(" Note read failed");
        }
    }

    private String readNote(int noteId) {
        note = noteServ.readNote(currentUser, noteId);
        String message = "";
        if (note.isEmpty()) {
           message =" Note read failed";

        } else {
           message = " Note read successfully!\n" + note;
        }
        return message;
    }

    private void editNote(int note) {
//        System.out.println(" Enter edited note: ");
        String editedNote = readNonEmptyString(" Enter edited note: ");

        boolean success = notesRepo.editNote(editedNote, activeUserID, note);

        if (success) {
            System.out.println(" Note " + note + " edit successfully");
        } else {
            System.out.println(" Note edit failed");
        }
    }

    private void editNoteAdmin(int note) {
//        System.out.println(" Enter edited note: ");
        String editedNote = readNonEmptyString(" Enter edited note: ");

        boolean success = notesRepo.editNoteAdmin(editedNote, note);

        if (success) {
            System.out.println(" Note " + note + " edit successfully");
        } else {
            System.out.println(" Note edit failed");
        }
    }

    private void deleteNote(int note) {
        boolean success = notesRepo.deleteNote(activeUserID, note);

        if (success) {
            System.out.println(" Note " + note + " deleted");
        } else {
            System.out.println(" Note delete failed");
        }
    }

    private void deleteNoteAdmin(int note) {
        boolean success = notesRepo.deleteNoteAdmin(note);

        if (success) {
            System.out.println(" Note " + note + " deleted");
        } else {
            System.out.println(" Note delete failed");
        }
    }

    private void deleteAllNoteAdmin() {
        System.out.println(" Are you sure you want to delete all notes from this app?\n y/n?");
        choiceS = readNonEmptyString("Make your choiceS: ");
        boolean success = false;

        switch (choiceS) {
            case "y":
                System.out.println("Are you really sure?");
                String choice2 = scanner.nextLine();
                if (choice2.equals("y")) {
                    success = notesRepo.deleteAllNoteAdmin();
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


//    private String getRole(String username, int id) {
//        boolean success = userRepo.getAdmin(activeUserName);
//
//        if (success) {
//            System.out.println(" Admin successful");
//            return ("ADMIN");
//        } else {
//            System.out.println(" Admin failed");
//            return ("USER");
//        }
//    }

    private boolean changePassword(int id) {


        String oldPassword = readNonEmptyString(" Enter your old password: ");
        oldPassword = encryptString(oldPassword);
        String newPassword = readNonEmptyString(" Enter your new password: ");
        newPassword = encryptString(newPassword);

        boolean success = userRepo.changePassword(id, oldPassword, newPassword);
        if (success) {
            System.out.println(" Change successful");
            return true;
        } else {
            System.out.println(" Change failed");
            return false;
        }
    }

    private boolean changeUsername(int id) {

        String username = readNonEmptyString(" Enter your new username: ");
        String password = readNonEmptyString(" Enter your password: ");
        password = encryptString(password);

        boolean success = userRepo.changeUsername(id, password, username);
        if (success) {
            System.out.println(" Change successful");
            return true;
        } else {
            System.out.println(" Change failed");
            return false;
        }
    }

}
