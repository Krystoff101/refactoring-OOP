package lessons;

import java.util.HashMap;

public class HashMapLittleExer{
    public static void main(String[] args) {

        HashMap<String, Integer> grades = new HashMap<>();

        grades.put("John",90 );
        grades.put("Mary",85);
        grades.put("Bob",95);
        grades.put("Alice",88);
        System.out.println("Print all students and grades:");
        for(String student: grades.keySet()){
            System.out.println(student + " : " + grades.get(student));
        }
        System.out.println("Print only the student names:");
        for(String student: grades.keySet()){
            System.out.println(student);
        }
        System.out.println("Print only the grades:");
        for(Integer student: grades.values()){
            System.out.println(student);
        }
        System.out.println("Check if \"Bob\" exists.:");
        System.out.println(grades.containsKey("Bob"));
        System.out.println("Update Mary's grade to 92:");
        grades.put("Mary", 92);
        System.out.println("Print Mary's new grade: ");
        System.out.println(grades.get("Mary"));
    }
}