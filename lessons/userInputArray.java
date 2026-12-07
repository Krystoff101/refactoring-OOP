package lessons;

import java.util.Scanner;

public class userInputArray{
    public static void main(String[] args)  {


        Scanner scanner = new Scanner(System.in);
        String[] films;
        int size;

        System.out.print("How many film do you want to watch: ");
        size = scanner.nextInt();
        scanner.nextLine();
        films = new String[size];

        for(int i = 0; i < films.length; i++){
            System.out.print("Enter a film: ");
            films[i] = scanner.nextLine();
        }
        System.out.println("Your favorite films are: ");
        for(String film : films){
            System.out.println(film);
        }





        scanner.close();
    }

}
