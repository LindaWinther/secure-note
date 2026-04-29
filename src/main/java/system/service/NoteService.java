package system.service;

import system.model.User;
import system.repository.NotesRepository;
import system.repository.UserRespository;
import system.ui.ConsoleMenu;

import java.util.List;

public class NoteService {

    String note;
    int activeUserID = -1;
    String activeUserName = null;
    int noteID = -1;
    boolean isAdmin = false;
    boolean adminMode = false;
    String role = null;
    String choiceS = null;
    int choiceI = -1;
    User currentUser = null;

//    private final AuthService authServ = new AuthService();
//    private final NoteService noteServ = new NoteService();
//    private final UserRespository userRepo = new UserRespository();
    private final NotesRepository notesRepo = new NotesRepository();




    public boolean addNote(User user, String note) {
       if (user == null || note == null || note.isBlank()) {
           return false;
       }
       return notesRepo.saveNote(user.getId(), note);
    }
//
//    public boolean deleteNote(User user, String note) {
//
//    }
//
//    public boolean editNote(User user, String note) {
//
//    }

    public List<Integer> showNotesID(User user, int choiceI) {
        if (user.isAdmin() && choiceI == 2) {
            return notesRepo.getListOfNoteID(user.getId());

        }else if (user.isAdmin()  && choiceI == 4) {
            return notesRepo.getListOfAllNoteID();
        } else {
            return notesRepo. getListOfNoteID(user.getId());

        }
    }

public String readNote(User user, int noteId) {
        String note = String.valueOf(notesRepo.readNote(user.getId(),noteId));
    if (user == null || noteId == 0 ) {
        return String.valueOf(false);
    }
    return note;
}



















}
