package studentlistmanager;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentListManager {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        Scanner scanner = new  Scanner(System.in);
        int choice = 0;
        do{
            System.out.println("**********************");
            System.out.println("lessons.Student List Manager");
            System.out.println("***********************");
            System.out.println("1. Add");
            System.out.println("2. View lessons.Student List");
            System.out.println("3. Exit");
            System.out.print("Enter your choice(1-3): ");

         try{
             choice = scanner.nextInt();
             scanner.nextLine();

             switch(choice) {

                 case 1 -> {
                     String newStudent = createStudent(scanner);
                     students.add(newStudent);
                     System.out.println(newStudent + " added!");
                 }
                 case 2 -> {
                     if(students.isEmpty()){
                         System.out.println("No students in the list yet.");
                     }
                     else{
                         for(String student : students){
                             System.out.println("-" + student);
                         }
                     }
                 }
                 case 3 -> System.out.println("Exiting....");
                 default -> System.out.println("Invalid option");

             }

         } catch (InputMismatchException e){
             System.out.println("Invalid option! Please input numbers only!");
             scanner.nextLine();
         }

        }while(choice != 3);
        scanner.close();


    }
    public static String createStudent(Scanner scanner){
        System.out.print("Enter student name: ");
        return scanner.nextLine();
    };



}
