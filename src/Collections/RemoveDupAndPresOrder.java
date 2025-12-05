//Write a program to remove the duplicates from given data structure but by preserving the insertion order
package Collections;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDupAndPresOrder {
    public static void main(String[] args) {
        String[] arr = {"Mohammed", "Shaikh", "Usman", "Shaikh", "Imran", "Abdul", "Nadeem"};
        int[] a={41,92,83,18,07,45};
       System.out.println("Before removing duplicates:");
       System.out.println(Arrays.toString(arr));
       LinkedHashSet set = new LinkedHashSet(Arrays.asList(arr)); //Convert the array to list
        System.out.println("After removing duplicate elements: ");
       System.out.println(set);

    }
}
