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

    public void addStudent(String name, int age){
        students.add(new Student(name, age));
    }
    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        for(int i = 0; i < students.size(); i++){
            System.out.println((i + 1) + ". " + students.get(i));
        }
        System.out.println();
    }
    public Student deleteStudent(int index){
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
        students.clear();
        String line;
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                if(parts.length == 2){
                    String name = parts[0].trim();
                    int age = Integer.parseInt(parts[1].trim());
                    students.add(new Student(name, age));
                }
            }

        }catch(IOException e){
            System.out.println("No save found " + e.getMessage());
        }


    }


}
