package lessons;

public class House {
    String Address;
    Room[] rooms;

    House(String Address){
        this.Address = Address;
        rooms = new Room[]{
                new Room("Bedroom", 30),
                new Room("Kitchen", 30),
                new Room("Bathroom", 30)
        };
    }
    void displayHouse(){
        System.out.println("Adress: " + Address);
        for(Room room : rooms){
            room.displayRoom();
        }
    }





}
