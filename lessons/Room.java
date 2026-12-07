package lessons;

public class Room {
    String roomName;
    int size;


    Room(String roomName, int size){

        this.roomName = roomName;
        this.size = size;
    }
    void displayRoom(){

        System.out.println("lessons.Room: " + roomName);
    }

}
