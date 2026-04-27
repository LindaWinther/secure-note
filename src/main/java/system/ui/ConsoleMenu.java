package system.ui;

import system.repository.NotesRepository;
import system.repository.UserRespository;
import system.service.AuthService;

import java.util.Scanner;

import static system.democode.Encryptor.encryptString;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final AuthService authService = new AuthService();
    private final UserRespository userRepo = new UserRespository();
    private final NotesRepository notesRepo = new NotesRepository();


    int activeUserID = -1;
    String activeUserName = null;
    int noteID = -1;
    boolean isAdmin = false;

    String choice = null;
    String stringStart =
            ("\n --- Secure Note ---"
                    + "\n 1. Register new user"
                    + "\n 2. Login"
                    + "\n 3. Exit\n");

    public void start() {
        while (true) {
            System.out.print(stringStart);
            choice = readNonEmptyString(" : ");

            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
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
                choice = readNonEmptyString(" : ");
                switch (choice) {
                    case "1":
                        addNote();
                        break;
                    case "2":
                        noteID = showNotesID();
                        if (noteID == -1) {
                            return;
                        }
                        readNote(noteID);
                        notesMenu(noteID);
                        break;
                    case "3":
                        settingsMenu();
                        break;
                    case "4":
                        if (!isAdmin) {
                            return;
                        }
                        if (isAdmin) {
                            noteID = showAllNotesID();
                            if (noteID == -1) {
                                return;
                            }
                            readNoteAdmin(noteID);
                            notesMenuAdmin(noteID);
                            break;
                        }
                    case "5":
                        if (isAdmin) {
                            deleteAllNoteAdmin();
                            break;
                        }
                    case "6":
                        return;
                    default:
                        System.out.println(" FEl!!!!");
                        break;
                }
            }
        }
    }

    public void notesMenu(int noteID) {
        while (true) {
            System.out.println(stringNoteMenu);
            choice = readNonEmptyString("Make your choice: ");
            switch (choice) {
                case "1":
                    editNote(noteID);
                    break;
                case "2":
                    deleteNote(noteID);
                    break;
                case "3":
                    System.out.println("Returning...");
                    return;
            }
        }
    }

    public void notesMenuAdmin(int noteID) {
        while (true) {
            System.out.println(stringNoteMenu);
            choice = readNonEmptyString(": ");
            switch (choice) {
                case "1":
                    editNoteAdmin(noteID);
                    break;
                case "2":
                    deleteNoteAdmin(noteID);
                    break;
                case "3":
                    return;
//                default:
//                    System.out.println("Something went wrong");
//                    break;
            }
        }
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }
            System.out.println(" Please enter a non-empty input!");
        }
    }

    private int readInt(String prompt) {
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

    private int readIntOrBack(String prompt) {
        while (true) {
            System.out.print(prompt + " (or press Enter to go back): ");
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

    String stringNoteMenu =
            ("\n --- Secure Note  ---"
                    + "\n 1. Edit note"
                    + "\n 2. Delete notes"
                    + "\n 3. Go back\n");

    String stringSettingsMenu =
            ("\n --- Secure Note  ---"
                    + "\n 1. Change username"
                    + "\n 2. Change password"
                    + "\n 3. Go back\n");


    public void settingsMenu() {
        while (true) {
            System.out.println(stringSettingsMenu);
            choice = readNonEmptyString("Make your choice: ");
            switch (choice) {
                case "1":
                    System.out.println("Under construction...");
                    changeUsername(activeUserID);
                    break;
                case "2":
                    changePassword(activeUserID);
                    break;
                case "3":
                    System.out.println("Returning...");
                    return;
            }
        }
    }

    private String userPrint() {
        String username = readNonEmptyString(" Enter username: ");
        return username;
    }

    private String passwordPrint() {
        String password = readNonEmptyString(" Enter password: ");
        password = encryptString(password);
        return password;
    }


    private void register() {
        String username = userPrint();
        String password = passwordPrint();

        boolean success = authService.register(username, password);
        if (success) {
            System.out.println(" Register successful");
        } else {
            System.out.println(" Register failed");
        }
    }

    private void login() {
        String username = userPrint();
        String password = passwordPrint();

        boolean success = authService.login(username, password);
        if (success) {
            if (userRepo.login(username, password)) {
                activeUserID = userRepo.getID(username);
                isAdmin = userRepo.getAdmin(username);

                userMenu();
            } else {
                System.out.println(" Login failed");
            }
        }
    }


    private void addNote() {
//        System.out.println(" Enter note: ");
        String note = readNonEmptyString(" Enter note: ");

        boolean success = notesRepo.saveNote(activeUserID, note);
        if (success) {
            System.out.println(" Note added successfully");
        } else {
            System.out.println(" Note add failed");
        }
    }

    private int showNotesID() {
        System.out.println(" Your notes.");

        boolean success = notesRepo.getListOfNoteID(activeUserID);

        if (!success) {
            System.out.println(" No notes found");
            return -1;
        }
//        System.out.println(" Chose a corresponding number:");

        return readIntOrBack(" Chose a corresponding number:");
//        try {
//            noteID = Integer.parseInt(scan.nextLine());
//            return noteID;
//        } catch (NumberFormatException e) {
//            System.out.println(" fel?");
//            return -1;
//        }
    }

    private int showAllNotesID() {
        System.out.println(" All users notes.");

        boolean success = notesRepo.getListOfAllNoteID();

        if (!success) {
            System.out.println(" No notes found");
            return -1;
        }

//        if (success) {
//            System.out.println(" List of notes read successfully");
//        } else {
//            System.out.println(" List of notes read failed");
//        }
//        System.out.println(" Chose a corresponding number:");

//        try {
//            noteID = Integer.parseInt(scan.nextLine());
//            return noteID;
//        } catch (NumberFormatException e) {
//            System.out.println(" fel?");
//            return -1;
//        }

        return readIntOrBack(" Chose a corresponding number:");
    }

    private void readNoteAdmin(int note) {
        boolean success = notesRepo.readNoteAdmin(note);

        if (success) {
            System.out.println(" Note read successfully");
        } else {
            System.out.println(" Note read failed");
        }
    }

    private void readNote(int note) {
        boolean success = notesRepo.readNote(activeUserID, note);

        if (success) {
            System.out.println(" Note read successfully");
        } else {
            System.out.println(" Note read failed");
        }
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
        choice = readNonEmptyString("Make your choice: ");
        boolean success = false;

        switch (choice) {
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


    private boolean getAdmin(String username, int id) {
        boolean success = userRepo.getAdmin(activeUserName);

        if (success) {
            System.out.println(" Admin successful");
            return true;
        } else {
            System.out.println(" Admin failed");
            return false;
        }
    }

    private boolean changePassword(int id) {

//        System.out.println(" Enter your old password: ");
//        String oldPassword = scanner.nextLine();
//        oldPassword = encryptString(oldPassword);
//        System.out.println(" Enter your new password: ");
//        String newPassword = scanner.nextLine();
//        newPassword = encryptString(newPassword);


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

//        System.out.println(" Enter your new username: ");
//        String username = scanner.nextLine();
//        System.out.println(" Enter your password: ");
//        String password = scanner.nextLine();
//        password = encryptString(password);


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
