package notesapp;

import java.util.ArrayList;

public class NotesManager {
    private ArrayList<Note> notes = new ArrayList<>();

    public void addNote(String content){
        notes.add(new Note(content));

    }

    public void viewNotes(){

        if(notes.isEmpty()){
            System.out.println("No notes found.\n");
        }
        else{
            for(int i = 0; i < notes.size(); i++){
                System.out.println((i + 1 + ". " + notes.get(i)));
            }
            System.out.println();

        }
    }
    public Note deleteNote(int index){

        if(index >= 0 && index < notes.size()){
            return notes.remove(index);
        }

        return null;
    }


}
