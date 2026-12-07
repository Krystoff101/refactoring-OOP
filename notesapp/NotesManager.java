package notesapp;

import java.util.ArrayList;

public class NotesManager {
    private ArrayList<Note> notes = new ArrayList<>();

    public void addNote(String content){
        notes.add(new Note(content));

    }


}
