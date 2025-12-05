package Collections;
import java.util.Comparator;
import java.util.TreeSet;

class DescOrder implements Comparator<String>{
    @Override
    public int compare(String s1, String s2) {
        int v1= s2.compareTo(s1);
    return v1;
    }
}

public class Treesetprogram2 {
    public static void main(String[] args) {
        System.out.println("Program Starts");
        DescOrder d1 = new DescOrder();
        //we can also do inheritance Treesetprogram2 d1 = new Treesetprogram2();
        TreeSet<String> ts1 = new TreeSet<>(d1);
        ts1.add("M");
        ts1.add("B");
        ts1.add("C");
        ts1.add("D");
        ts1.add("A");
        for(String s: ts1){
            System.out.println(s);
        }

        System.out.println("Program Ends");
    }
}
