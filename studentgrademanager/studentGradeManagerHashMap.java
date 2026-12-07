package studentgrademanager;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class studentGradeManagerHashMap {
    public static void main(String[] args){
        HashMap<String, Integer> students = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
       do{
           System.out.println("=========Student Grade Manager==========");
           System.out.println();
           System.out.println("1. Add Student");
           System.out.println("2. View Student Grade");
           System.out.println("3. View All Student");
           System.out.println("4. Update Grade");
           System.out.println("5. Remove Student");
           System.out.println("6. Display Total Student");
           System.out.println("7. Exit");
           System.out.print("Enter your choice(1-7): ");
         try{
             choice = scanner.nextInt();
             scanner.nextLine();

             switch (choice){
                 case 1 -> addStudent(students,scanner);
                 case 2 -> viewStudent(students,scanner);
                 case 3 -> viewAllStudent(students);
                 case 4 -> updateGrade(students,scanner);
                 case 5 -> removeStudent(students,scanner);
                 case 6 -> {
                     System.out.println("Total students: " + students.size());
                 }
                 case 7 -> {
                     System.out.println("Exiting...");
                 }
                 default -> System.out.println("Invalid choice");
             }
         }catch(InputMismatchException e){
             System.out.println("Invalid! Numbers only. \n");
             scanner.nextLine();

         }

       }while(choice !=7);
        scanner.close();
    }

    public static void addStudent(HashMap<String, Integer> students, Scanner scanner){
        String name;
        while(true) {
            System.out.println("Enter Student name: ");
            name = scanner.nextLine().trim().replaceAll("\\s+", " ");
             if(name.isEmpty()){
            System.out.println("Error: Name cannot be empty or just space.");
             }
              else if(!name.matches("[a-zA-Z ]+")){
               System.out.println("Error: Name must contain letters only(no numbers)");
              }
              else {
                  break;
              }
        }
        int value;
        while(true){
            System.out.println("Enter student grade: ");
            String gradeInput = scanner.nextLine().trim();
            if(gradeInput.isEmpty()){
                System.out.println("Error: Grade cannot be empty.");
            }
            else if(!gradeInput.matches("\\d+")){
                System.out.println("Error: Grade must contain numbers only (no letters).");
            }
            else{
                value = Integer.parseInt(gradeInput);
                break;
            }
        }

        students.put(name,value);
        System.out.println(name  + " Added Successfully");
    }
    public static void viewStudent(HashMap<String, Integer> students,Scanner scanner){
        System.out.print("Enter student name: ");
        String name  = scanner.nextLine().trim().replaceAll("\\s+", " ");
        if(students.containsKey(name)){
            System.out.println(name + "'s grade is: " + students.get(name));
        }else{
            System.out.println("No student found.");
        }
    }
    public static void viewAllStudent(HashMap<String, Integer> students){
        if (students.isEmpty())
        { System.out.println("No students found.");
            return;
        }
        for(Map.Entry<String, Integer> entry : students.entrySet()){
            String name = entry.getKey();
            Integer grade = entry.getValue();
            System.out.println(name + ": " + grade);
        }
    }
    public static void updateGrade(HashMap<String, Integer> students, Scanner scanner){
        System.out.println("Enter student name: ");
        String name  = scanner.nextLine().trim().replaceAll("\\s+", " ");
        if(students.containsKey(name)){
            System.out.println("Enter new grade: ");
            int grade = scanner.nextInt();
            scanner.nextLine();
            students.put(name,grade);
            System.out.println("Grade updated.");
        }
        else{
            System.out.println("Student not found");
        }


    }
    public static void removeStudent(HashMap<String, Integer> students, Scanner scanner){
        System.out.println("Enter student name to delete: ");
        String name = scanner.nextLine().trim().replaceAll("\\s+", " ");
        if (students.remove(name) != null) {
            System.out.println(name + " has been deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

}
