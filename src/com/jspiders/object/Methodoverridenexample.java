package com.jspiders.object;
class User extends Object {
    private String name;
    private int age;
    private int userid;
    private String email;
    private long phononumber;
    private char gender;

    //GETTERS FOR STRINGG
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {//
        return name;
    }
    public void setUserid(int userid) {
        this.userid = userid;
    }

    public int getUserid() {  //
        return userid;
    }

    public int getAge() {     //
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {  //
        return email;
    }

    public void setEmail(String email) {   //
        this.email = email;
    }

    public long getPhononumber() {   //
        return phononumber;
    }

    public void setPhononumber(long phononumber) {   //
        this.phononumber = phononumber;
    }

    public char getGender() {      //
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    @Override
    public int hashCode() {
        return userid;
    }
    @Override
    public String toString(){
        return "name:" +name + " Age: "+age;
    }
    @Override
    public boolean equals(Object o){ //JVM: The interpreter calls the equals() method on the user1 object, passing user2 as an argument.
        User u = (User) o;
        if (u.userid == this.userid){
            return true;
        }
        else{
            return false;
        }
    }

}

public class Methodoverridenexample {
    public static void main(String[] args) {
        User user1 = new User();
        user1.setAge(20);
        user1.setUserid(1);
        user1.setEmail("a@b.c");
        user1.setPhononumber(123);
        user1.setName("vaiivoiii");
        user1.setGender('M');

        User user2 = new User();
        user2.setUserid(1);
        user2.setAge(21);
        user2.setEmail("a@b.dd");
        user2.setPhononumber(12357698);
        user2.setName("vaiivoiii");


        int h1=user1.hashCode();
        System.out.println("h1:"+h1);
        System.out.println(user1);  //The println method checks the type of the argument user1. It recognizes it's an object and, by default, calls its toString it executes your custom code. It retrieves the name and age fields from the user1 object on the Heap and constructs the string "name:vaiivoiii Age: 20".
        boolean b1=user1.equals(user2);
        System.out.println("b1:"+b1);

    }
}
