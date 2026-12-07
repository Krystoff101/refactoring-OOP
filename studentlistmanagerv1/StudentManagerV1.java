package studentlistmanagerv1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagerV1 {
    public static void main(String[] args){
    ArrayList<String> students = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    boolean running = true;
    String filepath = "students.text";

          while(running){

              System.out.println("1. Add Students");
              System.out.println("2. View Students");
              System.out.println("3. Save Students");
              System.out.println("4. Load Students");
              System.out.println("5. Exit");
              System.out.print("Enter your choice(1-5): ");
              int choice = scanner.nextInt();
              scanner.nextLine();

              if(choice == 1){
                  System.out.println("Enter student name: ");
                  String name = scanner.nextLine();
                  students.add(name);
                  System.out.println(name + " added successfully.");
              }
              else if(choice == 2){
                  if(students.isEmpty()){
                      System.out.println("No students found.");
                  }
                  else {
                      for (String student : students) {
                          System.out.println(student);
                      }
                  }
              }
              else if(choice == 3){
                  if(students.isEmpty()){
                      System.out.println("No students to  save.");
                  }
                  else {

                      try (FileWriter writer = new FileWriter(filepath)) {
                          for (String student : students) {
                              writer.write(student + "\n");
                              System.out.println(student + "+saved");
                          }
                      } catch (FileNotFoundException e) {
                          System.out.println("File could not found.");

                      } catch (IOException e) {
                          System.out.println("File could not be saved.");

                      }
                  }
              }
              else if(choice == 4){
                  try(Scanner reader = new Scanner(new File(filepath))) {
                      students.clear();
                      while (reader.hasNextLine()) {
                          String student = reader.nextLine();
                          students.add(student);
                      }
                      System.out.println(students.size() + " students loaded.");
                  }
                  catch(FileNotFoundException e){
                      System.out.println("File could not be found");

                  }
                  catch (IOException e){
                      System.out.println("Something went wrong");
                  }
              }
              else if(choice == 5){
                  System.out.print("GoodBye");
                  running = false;
              }
              else
                  System.out.println("Invalid choice");


     }

    }

}
