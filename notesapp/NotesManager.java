package notesapp;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.ArrayList;

public class NotesManager {
    private final String filePath = "notes.txt";
    private ArrayList<Note> notes;
    public NotesManager(){
        notes = new ArrayList<>();
    }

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
    public void saveNotes(){
        try(FileWriter writer = new FileWriter(filePath)){
            for(Note note: notes){
                writer.write(note.getContent() + "\n");
            }
        }catch(IOException e){
            System.out.println("ERROR! saving file " + e.getMessage());

        }
    }


}
