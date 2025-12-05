package com.jspiders.object;

class sample extends Object{
    @Override
    public int hashCode() {
        int v1=100;
        return v1;
    }
    @Override
    public String toString() {
        String s1="hello";
        return s1;
    }
    @Override
    public boolean equals(Object o) {
    return true;
    }

}
public class demo{
    public static void main(String[] args) {
        System.out.println("program starts");
        demo d1=new demo();
        int h1=d1.hashCode();
        System.out.println("h1:"+h1);
        demo d2=new demo();
        String s2=d2.toString();
        System.out.println("s2:"+s2);
        demo d3=new demo();

    }
}
