package GuessingGame;

import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        boolean playagain;
    do{
        int guess = 0;
        int min = 1;
        int max = 100;
        int attemptNo = 0;
        int randomNumber  = random.nextInt(min, max + 1);
        System.out.println("Debug Secret Number: " + randomNumber);
        System.out.println("===========Guess The Number!=============");
        System.out.println("======let's play guess the number========");
        System.out.println("=========================================");

        System.out.printf("Guess a Number between %d-%d\n",min, max);
        do{
            System.out.print("Enter a Guess:");
            if(!scanner.hasNextInt()){
                System.out.println("Please enter a valid number!");
                scanner.next();
                continue;
            }
            guess = scanner.nextInt();

            if(guess < min || guess > max){
                System.out.println("please enter a number between " + min + " and " + max + "!");
                continue;
            }
            attemptNo++;
            if(guess< randomNumber){
                System.out.println("TOO LOW! try again");
            }
            else if(guess > randomNumber){
                System.out.println("TOO HIGH! try again");
            }
            else {
                System.out.println("CORRECT!! The number was" + randomNumber);
                System.out.println("# of attempts: " + attemptNo);
            }
        }while(guess != randomNumber );
        System.out.println("play again? (y/n):");
             playagain = scanner.next().equalsIgnoreCase("y");
    }while(playagain);
        System.out.println("Thanks for playing!");
        scanner.close();






    }
}
