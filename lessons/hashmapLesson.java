package lessons;

import java.util.HashMap;

public class hashmapLesson {
    public static void main(String[] args) {

        HashMap<String, Double> map = new HashMap<>();

        map.put("lumpia", 5.00);
        map.put("adobo", 60.00);
        map.put("sisig", 50.00);
        map.put("coconut", 0.50);
        map.replace("coconut",0.75);


        // map.remove("lumpia"); remove key from map object.
       // System.out.println(map.size()); for getting the size of kes and value.
        //System.out.println(map.containsKey("pancit")); to check if it contains keys and values
       // System.out.println(map.containsValue(.50)); check the values and returns a  boolean true or false
        /*    if (map.containsKey("pancit")) {
            System.out.println(map.get("lumpia"));
            }
            else {
            System.out.println("Key not Found!")
             }
         */
        for(String key : map.keySet()){
            System.out.println(key + " : $" + map.get(key)); // this is for customizing the printed map.
        }

    }
}
/*
HashMap = a data structure that store key-value pairs
Keys are unique, but Values can be duplicated
Does not maintain any order, but is memory efficient
HashMap<Key, Value>
 */