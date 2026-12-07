package lessons;

public class Student {
    String name;


    Student(String name){
        this.name = name;

    }
    @Override
   public String toString(){
        return name;
    }
}
