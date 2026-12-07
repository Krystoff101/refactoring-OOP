package lessons;

public class Friend {
    String name;
   static int numOfFriends;

   static String[] friendNames = new String[100];


    Friend(String name){
        this.name = name;
        friendNames[numOfFriends] = name;
        numOfFriends++;
        numOfFriends++;
    }
    static void showfriends(){
        System.out.println("You have " + numOfFriends + " " + "whose names are:" );
        for(int i = 0; i < numOfFriends; i++){
            System.out.println(friendNames[i]);
        }

    }

}
