package lessons;

public class Battery {
    String batteryCapacity;
    String status;

    Battery(String batteryCapacity, String status){
        this.batteryCapacity = batteryCapacity;
        this.status = status;

    }
    void displayBattery(){
        System.out.println("lessons.Battery Capacity: " + batteryCapacity);
        System.out.println("lessons.Battery Health: " + status);

    }

}
