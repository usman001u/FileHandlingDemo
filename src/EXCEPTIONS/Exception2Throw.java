package EXCEPTIONS;
import java.util.Scanner;

public class Exception2Throw {
    public static void main(String[] args) {
        System.out.println("Program Started...");
//        try{
//            int a=10;
//            int b=0;
//          int c=a/b;
//          System.out.println("C="+c);
//        }
//        catch(Exception e){
//            System.out.println("C="+e);
//            System.out.println("invalid b");
//        }
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the age");
//       int age= sc.nextInt();
//       // System.out.println("Enter the age");
//       // int age;
//        if(age>18){
//            throw new ArithmeticException("Sorry Buddyyy Not Eligible");
//        }
//        System.out.println("You can vote");
//        System.out.println("Program Ends...");

        /// ///Throws keyword -> This Keyword Is Used Explicitely by the programmer
        int age=15;
        if(age<=18){
            throw new ArithmeticException("Not Allowed Buddy");
        }
        System.out.println("Age : "+age);
        System.out.println("Program Ended...");
    }
}
