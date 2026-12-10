package studentmanagerproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class StudentManager {
    private final String filePath = "studentsRecord.txt";
    private ArrayList<Student> students;

    public StudentManager(){
        students = new ArrayList<>();
    }

    public void AddStudents(String name, int age){
        students.add(new Student(name, age));
    }
    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        for(Student student : students){
            System.out.println(student);
        }
        System.out.println();
    }
    public Student deleteStudents(int index){
        if(students.isEmpty()){
            System.out.println("No students found");
            return null;
        }
        if(index >= 0 && index < students.size()){
            return students.remove(index);
        }
        return  null;

    }
    public void saveStudents(){
        try(FileWriter writer = new FileWriter(filePath)){
            for(Student student : students){
                writer.write(student.getName() + "," + student.getAge() + "\n");
            }

        }catch(IOException e){
            System.out.println("Error Saving File!!! " + e.getMessage());
        }
    }
    public void loadStudents(){
        String line;
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath));){
            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                String name = parts[0];
                int age = Integer.parseInt(parts[1]);
                students.add(new Student(name, age));
            }

        }catch(IOException e){
            System.out.println("No save found" + e.getMessage());
        }


    }


}
