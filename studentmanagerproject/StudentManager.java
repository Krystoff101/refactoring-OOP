package studentmanagerproject;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager(){
        students = new ArrayList<>();
    }

    public void AddStudent(String name, int age){
        students.add(new Student(name, age));
    }


}
