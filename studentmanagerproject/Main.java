package studentmanagerproject;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        StudentManager studentManager = new StudentManager();
        studentManager.loadStudents();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while(running){
            System.out.println("=========================");
            System.out.println("  STUDENT MANAGER APP");
            System.out.println("=========================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Save Student");
            System.out.println("5. Load Students");
            System.out.println("6. Exit");
            System.out.println("Enter your choice(1-6): ");
            int choice = 0;
            try{

                choice = scanner.nextInt();
                scanner.nextLine();
            }catch(InputMismatchException e){
                System.out.println("Invalid input! Enter a number(1-6).\n");
                continue;
            }
            switch(choice){
                case 1 -> {
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    studentManager.addStudent(name, age);
                    System.out.println("student added!");
                }
                case 2 -> studentManager.viewStudents();
                case 3 -> {
                    studentManager.viewStudents();
                    try{
                        System.out.print("Enter student number to delete: ");
                        int studentNumber = scanner.nextInt();
                        scanner.nextLine();
                        Student deleteStudent = studentManager.deleteStudent(studentNumber - 1);
                        if(deleteStudent != null){
                            System.out.println("Delete: " + deleteStudent.getName());
                        }
                        else{
                            System.out.println("Invalid student number.");
                        }
                    }catch(InputMismatchException e){
                        System.out.println("Invalid. Only number");
                        scanner.nextLine();
                        continue;
                    }

                }
                case 4 ->{
                    studentManager.saveStudents();
                    System.out.println("student saved!");
                }
                case 5 ->{
                    studentManager.loadStudents();
                    System.out.println("student loaded!");
                }
                case 6 ->{
                    running = false;
                    System.out.println("GoodBye");
                }
                default -> System.out.println("Invalid choice.\n");

            }
        }



        scanner.close();
    }
}
