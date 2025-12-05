//We are using linked list as a queue
//We can use both list and queue
package Collections;
import java.util.LinkedList;
public class collection2 {
    public static void main(String[] args) {
        System.out.println("Program starts");

        LinkedList list = new LinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(3);

        // System.out.println("List Size:"+list.size());

        //System.out.println(list.poll());

        System.out.println("List Size:" + list.size());
        //while(list.isEmpty()==false){
        // while(!list.isEmpty()){
        System.out.println(list.poll());
        System.out.println(list.size());
        System.out.println(list.poll());
        System.out.println(list.size());
        System.out.println(list.get(2));

        System.out.println("Program ends");
    }
}
