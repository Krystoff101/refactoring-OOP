package lessons;

public class Employee {
    String name;
    static int employeeCount;

    Employee(String name){
        this.name = name;
        employeeCount++;
    }
    static void showEmployeeCount(){
        System.out.println("Total lessons.Employee:" + employeeCount);
    }
    @Override
    public String toString(){
        return  name;
    }
}
