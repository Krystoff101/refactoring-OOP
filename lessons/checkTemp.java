package lessons;

import java.util.Scanner;

public class checkTemp {
    public static void main(String[] args){
        int temp = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter temperature:");
        temp = scanner.nextInt();
        String result = checkTemperature(temp);
        System.out.println(result);




    }
    static String checkTemperature(int temp){
            if(temp >30){
                return "Hot";
            }
            else if(temp >= 20 ){
                return "Warm";
            }
            else {
                return "Cold";
            }

    }
}