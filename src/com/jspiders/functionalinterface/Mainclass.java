package com.jspiders.functionalinterface;
//@FunctionalInterface
interface Run{
    public void test(int num);
}

public class Mainclass {
    public static void main(String[] args){
        System.out.println("program starts");
        Run r = (int num)->{
           for(int i=1; i<=num; i++){
               System.out.println(i);
           }
        };
        //Run ref1=(int num)->{
        //};
        r.test(5);
        System.out.println("program ends");
    }
}
