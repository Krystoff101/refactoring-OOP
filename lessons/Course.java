package lessons;

public class Course {
    String courseName;
    Student[] students;

    Course(String courseName,Student[] students){

        this.courseName = courseName;
        this.students = students;

    }
    void showStudents(){
        System.out.println("lessons.Course:" + " " + courseName);

        for(Student student : students){
            System.out.println("lessons.Student: " + student);
        }


    }

}
