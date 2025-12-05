//Write the program to remove the duplicates by preserving the order from given array int[] a={40,92,117,97,92,40)
package Collections;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDupAndPresOrder2 {
    public class RemoveDupAndPresOrder {
        public static void main(String[] args) {
            int[] a={41,92,83,18,07,45};
             System.out.println("Before removing duplicates:");
            LinkedHashSet set2= new LinkedHashSet(Arrays.asList(a));
            System.out.println("After removing duplicate elements: ");
            System.out.println(set2);

        }
    }

}
