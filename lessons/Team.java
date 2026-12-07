package lessons;

public class Team {

    String teamName;
    Player[] players;

    Team(String teamName, Player[] players){
        this.teamName = teamName;
        this.players = players;
    }
    void showPlayers(){
        System.out.println("lessons.Team:" + teamName);
        System.out.println();
        for(Player player : players){
            System.out.println("lessons.Player: " +  player);
        }

    }
}
