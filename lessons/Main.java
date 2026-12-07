package lessons;
public class Main {
    public static void main(String[] args) {


        try{
            Integer.parseInt("ABC");
        }
        catch(NumberFormatException e){
            System.out.println("Bad Number");
        }


    }
}
/*
Multi-Threading = Enables a program to run multiple threads concurrently
(Thread = A set of instructions that run independently)
Useful for background tasks or time-consuming operations
 */
