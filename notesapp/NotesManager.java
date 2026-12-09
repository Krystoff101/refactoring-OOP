package notesapp;

import java.io.*;
import java.util.ArrayList;

public class NotesManager {
    private final String filePath = "notes.txt";
    private ArrayList<Note> notes;
    public NotesManager(){
        notes = new ArrayList<>();
    }

    public void addNote(String content){
        notes.add(new Note(content));
        System.out.println("Note Added");

    }

    public void viewNotes(){

        if(notes.isEmpty()){
            System.out.println("No notes found.\n");
        }
        else{
            for(int i = 0; i < notes.size(); i++){
                System.out.println((i + 1 + ". " + notes.get(i).getContent()));
            }
            System.out.println();

        }
    }
    public Note deleteNote(int choice){
        int index = choice -1;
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

    public void loadNote(){
        notes.clear();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) != null){
                Note note = new Note(line);
                notes.add(note);
            }
            System.out.println("Notes loaded successfully.");
        }catch(IOException e){
            System.out.println("No saved notes found.");
        }
    }
    public void deleteNotes(int  choice){

        if(notes.isEmpty()){
            System.out.println("No notes available");
            return;
        }

        if (choice < 1 || choice > notes.size()) {
            System.out.println("Invalid note number. ");
            return;
        }
        notes.remove(choice -1);
        System.out.println("Note deleted successfully.");
    }
}
