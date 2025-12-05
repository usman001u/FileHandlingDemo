//Write a program to map two list into a map
package Collections;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class ListIntoMap {
    public static void main(String[] args) {
        ArrayList keys = new ArrayList();
        keys.add(1);
        keys.add(2);
        ArrayList values = new ArrayList();
        values.add("A");
        values.add("B");

        LinkedHashMap set = new LinkedHashMap();
        for (int i = 0; i < keys.size(); i++) {
            set.put(keys.get(i), values.get(i));
            System.out.println(set);
        }
    }
}
