package rockPaperScissorGame;

import java.util.Random;
import java.util.Scanner;

public class rockPaperScissorGame {
    public static void main(String[] args){

        // ROCK PAPER SCISSOR GAME

        // GET CHOICE FROM THE USER
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissor"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";
        do{
            System.out.println("Enter your move(rock, paper, scissor:): ");
            playerChoice = scanner.nextLine().toLowerCase();
            if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissor") ){
                System.out.println("Invalid move");
                continue;
            }
            // GET RANDOM CHOICE FOR THE COMPUTER
            computerChoice = choices[random.nextInt(3)];
            System.out.println("lessons.Computer's move: " + computerChoice);
            //CHECK WIN CONDITION
            if(playerChoice.equals(computerChoice)){
                System.out.println("Tie");
            }
            else if((playerChoice.equals("rock") && computerChoice.equals("scissor")) ||
                    (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                    (playerChoice.equals("scissor") && computerChoice.equals("paper"))){
                System.out.println("You win");
            }
            else{
                System.out.println("You lose");
            }
            System.out.print("Play again (yes or no): ");
            playAgain = scanner.nextLine().toLowerCase();
        }while(playAgain.equals("yes"));


        System.out.println("Goodbye");


        scanner.close();
    }
}