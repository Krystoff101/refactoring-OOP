package notesapp;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        NotesManager notesManager = new NotesManager();
        Scanner scanner = new Scanner(System.in);
        notesManager.loadNote();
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
                    case 1 -> {
                        System.out.println("Enter note: ");
                        String content = scanner.nextLine();
                        notesManager.addNote(content);
                    }
                    case 2 -> notesManager.viewNotes();
                    case 3 -> notesManager.saveNotes();
                    case 4 -> notesManager.loadNote();
                    case 5 -> {
                        notesManager.viewNotes();

                        System.out.println("Enter note number: ");
                        int noteNumber = scanner.nextInt();
                        scanner.nextLine();

                        notesManager.deleteNote(noteNumber);
                    }
                    case 6 -> {notesManager.saveNotes(); System.out.println("Goodbye");}
                    default -> System.out.println("Invalid option! Choose option(1-6) only");
                }

            }catch(InputMismatchException e){
                System.out.println("Invalid! Numbers only. \n");
                scanner.nextLine();
            }
        }while(choice !=6);

        scanner.close();



    }

}
