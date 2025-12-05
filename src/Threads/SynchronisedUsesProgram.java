package Threads;

import java.util.ArrayList;

public class SynchronisedUsesProgram {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        ArrayList<Integer> l1 = new ArrayList<Integer>(); //HERE WE HAVE TO CREATE ARRAYLIST OBJ
        System.out.println("Size of list: " + l1.size());
        Runnable task = () ->{
          synchronized (l1) { //This is used because the arraylist is an in-build not userdefined
              for (int i = 1; i <= 100; i++) {
                  l1.add(i);
              }
          }
            System.out.println("Size of list: " + l1.size());
        };
        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        thread1.start();
        thread2.start();
        System.out.println("Main Ends...");
    }
}
