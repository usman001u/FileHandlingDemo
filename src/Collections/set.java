package Collections;

import java.util.HashSet;

public class set {
    public static void main(String[] args) {
       // HashSet<String> hs = new HashSet<String>();
    HashSet<Integer> set = new HashSet<>();
    set.add(10);
    set.add(20);
    set.add(30);
    set.add(null);
    set.add(40);
    set.add(50);
    set.add(70);
        System.out.println(set.size());

    for(Integer value:set){
       // for(int i=0;i<set.size();i++) {
       // if(value!=null && value%2==0){
            System.out.println(value);
        //}
    }
    }
}
