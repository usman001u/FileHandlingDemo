package Collections;

import java.util.ArrayList;

public class collection1 {
    public static void main(String[] args) {
        System.out.println("program start");
        ArrayList<Integer> a1=new ArrayList<>();
        //
        a1.add(10);
        a1.add(20);
        a1.add(30);
        a1.add(40);
        a1.add(40);//Duplicates are allowed
        a1.add(50);
        a1.add(null);//Multiple null values are allowed
        //This will print as the insertion order
        System.out.println(a1.size());
        System.out.println(a1.get(0));

        int upperbound=a1.size();
        System.out.println(upperbound);

        for(int i=0;i<a1.size();i++){
            System.out.println(a1.get(i));
        }
        System.out.println("program end");
    }
}

//Duplicate values are allowed
//Null values are allowed
//Searching is faster
