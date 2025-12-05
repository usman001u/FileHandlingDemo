package com.jspiders.methodoverriden;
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
        return " name:" +name + " Age: "+age;
    }
    @Override
    public boolean equals(Object o){
        User u = (User) o;
        if(u.userid == this.userid){
            return true;
        }
        else{
            return false;
        }
    }

}

public class methodoverridenexample {
    public static void main(String[] args) {
        User user1 = new User();
        user1.setAge(10);
        user1.setName("Jim");
        user1.setGender('M');
        user1.setPhononumber(123);
        user1.setGender('m');

        User user2 = new User();
        user2.setAge(10);
        user2.setName("Jim");
        user2.setGender('m');
        user2.setPhononumber(12345435);
        user2.setUserid(12);


        int h1=user1.hashCode();
        System.out.println("h1:"+h1);
        System.out.println(user1);
        boolean b1=user1.equals(user2);
        System.out.println("b1:"+b1);
    }
}
