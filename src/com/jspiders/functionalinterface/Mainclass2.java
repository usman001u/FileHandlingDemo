package com.jspiders.functionalinterface;
import java.util.function.Predicate;

public class Mainclass2 {
    public static void main(String[] args){
        System.out.println("program starts");
        Predicate<Integer> p1=(Integer num)->{//upcasting
            System.out.println("input :"+num);
          return num % 2==0;
        };
        boolean res=p1.test(5);
        System.out.println(res);
        boolean flag=p1.test(4);
        System.out.println(flag);
    }
}
