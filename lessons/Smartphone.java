package lessons;

public class Smartphone {
    String model;
    Battery battery;

    Smartphone(String model){
        this.model = model;
        battery = new Battery("5000mAh", "Good");
    }
    void showPhone(){
        System.out.println("Phone Model: " + model);
        battery.displayBattery();
    }
}
