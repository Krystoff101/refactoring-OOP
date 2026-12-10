package studentmanagerproject;

import java.util.ArrayList;

public class StudentManager {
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


}
