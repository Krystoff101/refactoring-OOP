package notesapp;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NoteApp {
    public static final String filePath = "notes.txt";
    public static void main(String[] args) {

        ArrayList<String> notes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        loadNotes(notes);
        int choice = 0;
        do{
            System.out.println("=================");
            System.out.println("      Notes      ");
            System.out.println("=================");
            System.out.println("1. Add note");
            System.out.println("2. View Notes");
            System.out.println("3. Save Notes");
            System.out.println("4. Load Notes");
            System.out.println("5. Delete Notes");
            System.out.println("6. Exit");
            System.out.print("Choose(1-6): ");
            try{
                choice = scanner.nextInt();
                scanner.nextLine();

                switch(choice){
                    case 1 -> addNotes(notes,scanner);
                    case 2 -> viewNotes(notes);
                    case 3 -> saveNotes(notes);
                    case 4 -> loadNotes(notes);
                    case 5 -> deleteNotes(notes,scanner);
                    case 6 -> {saveNotes(notes); System.out.println("Goodbye");}
                    default -> System.out.println("Invalid option! Choose option(1-6) only");
                }

            }catch(InputMismatchException e){
                System.out.println("Invalid! Numbers only. \n");
                scanner.nextLine();
            }
        }while(choice !=6);

        scanner.close();



    }
    public static void addNotes(ArrayList<String> notes, Scanner scanner){
        String note;
        while(true){
            System.out.println("Enter note: ");
            note = scanner.nextLine().trim();
            if(!note.isEmpty()){
                break;
            }
            System.out.println("Note cannot be empty. Please try again.");
        }
        DateTimeFormatter Formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String noteWithTime = "[" + LocalDateTime.now().format(Formatter) + "] " + note;
        notes.add(noteWithTime);
        System.out.println("Note added!");

    }
    public static void viewNotes(ArrayList<String> notes){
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
    public static void saveNotes(ArrayList<String> notes){
        try(FileWriter writer = new FileWriter(filePath)){
            for(String note : notes){
                writer.write(note + "\n");
            }
            System.out.println("Saved!");
        }catch(IOException e){
            System.out.println("ERROR! saving file " + e.getMessage());
        }
    }
    public static void loadNotes(ArrayList<String> notes){
        try(Scanner reader = new Scanner(new FileReader(filePath))){
            notes.clear();
            while(reader.hasNextLine()){
                String note = reader.nextLine().trim();
                 if(!note.isEmpty()){
                     notes.add(note);
                }
            }
            if(notes.isEmpty()){
                System.out.println("No notes to load.");
            }
            else{
                System.out.println("Notes loaded");
            }
        }catch(FileNotFoundException e){
            System.out.println("No saved  file found.\n");

        }
    }
    public static void deleteNotes(ArrayList<String> notes, Scanner scanner){
        if(notes.isEmpty()){
            System.out.println("No notes to remove. \n");
            return;
        }
        viewNotes(notes);
        boolean  validChoice = false;
        while(!validChoice){
            System.out.println("Enter the number to remove note(or 0 to cancel):");
            try{
                int choice = scanner.nextInt();
                scanner.nextLine();
                if(choice == 0){
                    System.out.println("Cancelled.\n");
                    validChoice = true;
                }
                else if(choice >= 1 && choice <= notes.size()){
                    String removed = notes.remove(choice - 1);
                    System.out.println("Removed: " + removed + "\n");
                    validChoice = true;
                }
                else{
                    System.out.println("Invalid number! choose between 1 and " + notes.size() + "\n");
                }
            }catch(InputMismatchException e){
                System.out.println("Invalid Input! Try again! \n");
                scanner.nextLine();
            }


        }
    }
}
