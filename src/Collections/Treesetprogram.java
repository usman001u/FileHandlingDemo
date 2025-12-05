package Collections;

import java.util.TreeSet;

public class Treesetprogram {
    public static void main(String[] args) {
        System.out.println("Program Starts");
        TreeSet<String> ts1= new TreeSet<>();
        ts1.add("B");
        ts1.add("C");
        ts1.add("D");
        ts1.add("E");
        ts1.add("F");
        ts1.add("A");

        for(String s: ts1){
            System.out.println(s);
        }
    }
}
