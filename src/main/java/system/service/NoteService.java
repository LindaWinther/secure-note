package system.service;

import system.model.User;
import system.repository.NotesRepository;

import java.util.List;

public class NoteService {

    String note;
    private final NotesRepository notesRepo = new NotesRepository();


    public boolean addNote(User user, String note) {
        if (user == null || note == null || note.isBlank()) {
            return false;
        }
        return notesRepo.saveNote(user.getId(), note);
    }

    public List<Integer> showNotesID(User user, int choiceI) {
        if (user.isAdmin() && choiceI == 2) {
            return notesRepo.getListOfNoteID(user.getId());
        } else if (user.isAdmin() && choiceI == 4) {
            return notesRepo.getListOfAllNoteID();
        } else {
            return notesRepo.getListOfNoteID(user.getId());

        }
    }

    public String readNote(User user, int noteId, int choiceI) {

        if (user == null || noteId == 0) {
            return String.valueOf(false);
        }
        if (!user.isAdmin()) {
            return notesRepo.readNote(user.getId(), noteId);
        }
        if (user.isAdmin() && choiceI == 2) {
            return notesRepo.readNote(user.getId(), noteId);
        }
        if (user.isAdmin() && choiceI == 4) {
            return notesRepo.readNoteAdmin(noteId);
        } else {
        return null;}
    }

    public boolean editNote(User currentUser, int noteID, String editedNote, int choiceI) {

        if (currentUser == null || noteID == 0) {
            return false;
        }
        if (!currentUser.isAdmin()) {
            return notesRepo.editNote(editedNote, currentUser.getId(), noteID);
        }
        if (currentUser.isAdmin() && choiceI == 2) {
            return notesRepo.editNote(editedNote, currentUser.getId(), noteID);
        }
        if (currentUser.isAdmin() && choiceI == 4) {
            return notesRepo.editNoteAdmin(editedNote, noteID);
        } else return false;
    }

    public boolean deleteNote(User currentUser, int noteID, int choiceI) {

        if (!currentUser.isAdmin()) {
            return notesRepo.deleteNote(currentUser.getId(), noteID);
        }
        if (currentUser.isAdmin() && choiceI == 2) {
            return notesRepo.deleteNote(currentUser.getId(), noteID);
        }
        if (currentUser.isAdmin() && choiceI == 4) {
            return notesRepo.deleteNoteAdmin(noteID);
        }
        if (currentUser.isAdmin() && choiceI == 5) {
            return notesRepo.deleteAllNoteAdmin();
        } else return false;
    }

}
