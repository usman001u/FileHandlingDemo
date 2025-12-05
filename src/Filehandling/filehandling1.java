package Filehandling;
import java.io.*;
class filehandling1 {
   static   String foldername = "JavaClass";

    public static void CreateFolder() {
        File f1 = new File("D:\\" + foldername);
        f1.mkdir(); //Used to create a new folder
        System.out.println("Folder Created");
    }

    public static void CreateFile(String filename) {
        try {
            File F1 = new File("D:\\" + foldername + "\\" + filename);
            F1.createNewFile();
            System.out.println("File Created");
        } catch (Exception e) { //Filenotfound or path is wrong
            System.out.println("File Not Created");
           // throw new RuntimeException(e);
        }
    }
    public static void ReadFile(String filename) {
        File F1 = new File("D:\\" + foldername + "\\" + filename);
        try {
            int size = (int) F1.length();//Find the no of chars in file
            FileReader fr = new FileReader(F1);
            char[] data = new char[size];
            fr.read(data);
            String str = String.valueOf(data);
            System.out.println(str);
        } catch (IOException e) {


        }
    }

    public static void writedatatofile(String data, String filename) {
        try {
            FileWriter fw = new FileWriter("D:\\" + foldername + "\\" + filename);
            fw.write(data); // Hamara code to buffer
            fw.flush(); // Buffer to file
            System.out.println("File written to the file");

        } catch (IOException e) {
            System.out.println("File Not Created");
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        System.out.println("Main Starts");

        CreateFolder();
        CreateFile("Demo.txt");
        writedatatofile("MySelf Mohammed Usman Shaikh", "Demo.txt");
        ReadFile("Demo.txt");



        System.out.println("Main Ends");
    }
}
