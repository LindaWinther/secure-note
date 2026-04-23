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
            choice = scanner.nextLine();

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
                    + "\n 3. Logout"
                    + "\n ------------");

    String stringAdminMenu =
            ("\n --- Secure Note ---"
                    + "\n 1. New note"
                    + "\n 2. See notes"
                    + "\n --- Admin page ---"
                    + "\n 3. Show all users notes"
                    + "\n 4. Delete all notes"
                    + "\n 5. Logout"
                    + "\n ------------");
    ;

    public void userMenu() {
        while (true) {
            if (activeUserID > 0) {
                if (!isAdmin) {
                    System.out.println(stringUserMenu);
                } if (isAdmin) {
                    System.out.println(stringAdminMenu);
                }
                choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        addNote();
                        break;
                    case "2":
                        noteID = showNotesID();
                        readNote(noteID);
                        notesMenu(noteID);
                        break;
                    case "3":
                        if (!isAdmin) {
                            return;
                        }
                        if (isAdmin) {
                            noteID = showAllNotesID();
                            readNoteAdmin(noteID);
                            notesMenuAdmin(noteID);
                            break;
                        }
                    case "4":
                        if (isAdmin) {
//                   deleteAllNote();
                            return;
                        }
                    default:
                        System.out.println(" FEl!!!!");
                        break;
                }
            }
        }
    }

    public void notesMenu(int noteID) {
        while (true) {
            System.out.println(menuChoice3);
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    editNote(noteID);
                    break;
                case "2":
                    deleteNote(noteID);
                    break;
                case "0":
                    System.out.println("Returning...");
                    return;
            }
        }
    }

    public void notesMenuAdmin(int noteID) {
        while (true) {
            System.out.println(menuChoice3);
            String choice3 = scanner.nextLine();
            switch (choice3) {
                case "1":
                    editNoteAdmin(noteID);
                    break;
                case "2":
                    deleteNote(noteID);
                    break;
                case "3":
               return;
//                default:
//                    System.out.println("Something went wrong");
//                    break;
            }
        }
    }


    String menuChoice3 =
            ("\n --- Secure Note ---"
                    + "\n 1. Edit note"
                    + "\n 2. Delete notes"
                    + "\n 3. Go back\n");


//    public void adminMenu() {
//        while (run4) {
//            System.out.println(adminMenu2);
//            String choice5 = scanner.nextLine();
//            switch (choice5) {
//                case "1":
//                    run3 = true;
//                    noteID = showAllNotesID();
//                    readNoteAdmin(noteID);
//                    notesMenu(noteID);
//                    break;
//                case "2":
//                    break;
//                case "3":
//                    run4 = false;
////                             = true;
//
//                default:
//                    System.out.println("Something went wrong");
//                    break;
//            }
//        }
//    }

    String adminMenu1 =
            ("\n --- Secure Note ---"
                    + "\n --- Admin page ---"
                    + "\n 1. Use app as administrator"
                    + "\n 2. Use app as user"
                    + "\n 3. Exit\n");

    String adminMenu2 =
            ("\n --- Secure Note ---"
                    + "\n --- Admin page ---"
                    + "\n 1. Show all notes"
                    + "\n 2. Delete all notes"
                    + "\n 3. Exit\n");

//    String adminMenu3 =
//            ("\n --- Secure Note ---"
//                    + "\n --- Admin page ---"
//                    + "\n 1. Show all notes"
//                    + "\n 3. Delete all notes"
//                    + "\n 3. Exit\n");

    private String userPrint() {
        System.out.println(" Enter username: ");
        String username = scanner.nextLine();
        return username;
    }

    private String passwordPrint() {
        System.out.println(" Enter password: ");
        String password = scanner.nextLine();
//        System.out.println("Password: " + password);
        password = encryptString(password);
//        System.out.println("Password: " + password);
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

        if (userRepo.login(username, password)) {
            activeUserID = userRepo.getID(username);
            isAdmin = userRepo.getAdmin(username);

            userMenu();
        } else {
            System.out.println(" Login failed");
        }
    }


    private void addNote() {
        System.out.println(" Enter note: ");
        String note = scanner.nextLine();

        boolean success = notesRepo.saveNote(activeUserID, note);
        if (success) {
            System.out.println(" Note added successfully");
        } else {
            System.out.println(" Note add failed");
        }
    }

    private int showNotesID() {
        Scanner scan = new Scanner(System.in);
        System.out.println(" Your notes.");

        boolean success = notesRepo.getListOfNoteID(activeUserID);
        if (success) {
            System.out.println(" List of notes read successfully");
        } else {
            System.out.println(" List of notes read failed");
        }
        System.out.println(" Chose a corresponding number:");

        noteID = Integer.parseInt(scan.nextLine());
        return noteID;
    }

    private int showAllNotesID() {
        Scanner scan = new Scanner(System.in);
        System.out.println(" All users notes.");

        boolean success = notesRepo.getListOfAllNoteID();
        if (success) {
            System.out.println(" List of notes read successfully");
        } else {
            System.out.println(" List of notes read failed");
        }
        System.out.println(" Chose a corresponding number:");

        noteID = Integer.parseInt(scan.nextLine());
        return noteID;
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
        System.out.println(" Enter edited note: ");
        String editedNote = scanner.nextLine();

        boolean success = notesRepo.editNote(editedNote, activeUserID, note);

        if (success) {
            System.out.println(" Note " + note + " edit successfully");
        } else {
            System.out.println(" Note edit failed");
        }
    }

    private void editNoteAdmin(int note) {
        System.out.println(" Enter edited note: ");
        String editedNote = scanner.nextLine();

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
}
