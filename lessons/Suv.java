package lessons;

public class Suv {

    String model;
    String color;

    Suv(String model, String color){
        this.model = model;
        this.color = color;
    }

    void drive(){
        System.out.println("You drive the " + this.color + " " + this.model);

    }
}
