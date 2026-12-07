package lessons;

import java.util.Scanner;

public class lastAndFirstIndex {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] animals = {
                "cat",
                "dog",
                "cat",
                "bird",
                "cat",
                "dog",    };
        boolean isFound = false;
        String target;
        int count = 0;
        int lastIndex = -1;
        // int firstIndex = -1;
        System.out.print("Enter a animal: ");
        target = scanner.nextLine();

        for (int i = 0; i < animals.length; i++) {
            if (animals[i].equalsIgnoreCase(target)) {
                lastIndex = i;

            }



        }
      /* for firstindex result   for (int i = 0; i < animals.length; i++) {
                                      if (animals[i].equalsIgnoreCase(target)&& firstIndex == -1) {
                                                   firstIndex = i;
                                                 System.out.println("First Occurrence at index: ");
                                         }



                                       }
                                       */

        if(lastIndex == -1){
            System.out.println("animal not found:");

        }
        else{
            System.out.println("Last occurrence at index :" + lastIndex);
        }
    }
}