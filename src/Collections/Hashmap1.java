package Collections;

import java.util.HashMap;

public class Hashmap1 {
    public static void main(String[] args) {
        HashMap<Integer, String> h = new HashMap<>();
        h.put(1, "Usman");
        h.put(2, "Rahul");
        h.put(3, "Sharukh");
        h.put(5, "Salman");
        h.put(6, "Aman");

       // for (Integer key : h.keySet()) {
        // if (key % 2 == 0)
        for(String key : h.values()){ //This values() will only return the values..
           // if (key.startsWith("s")) {
            if(key.charAt(0)=='m' || key.charAt(0)=='M' || key.charAt(0)=='R' || key.charAt(0)=='R'){
                System.out.println(h.get(key));
            }
        }
    }
}
//Write a program to remove the duplicates from given data structure but by preserving the insertion order