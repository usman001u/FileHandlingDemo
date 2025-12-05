package Filehandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class filesDemo {
    public static String foldername = "JavaClass";

    //CreateFolder
    public static void createFolder() {
        File folder = new File(foldername);
        folder.mkdir();
    }

    public static void CreateFile(String filename) {
        try {
            File file = new File(foldername + filename);
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void WriteFile(String filename, String data) {
        try {
            FileWriter file = new FileWriter(foldername + filename);
            file.write(data);
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void ReadFile(String filename) {
        try {
            File f1 = new File(foldername + filename);
            int len = (int) f1.length();//number of chars in given file
            FileReader fw = new FileReader(f1);
            char[] c1 = new char[len];
            fw.read(c1);
            String data = String.valueOf(c1);
            System.out.println(data);
            System.out.println("File writing completed successfully");
        }
        catch(IOException e) {
                System.out.println("Error reading file");
                e.printStackTrace();
            }
        }

        public static void main (String[]args)
        {
            System.out.println("Program starts...");
            createFolder();
            CreateFile(foldername);
            ReadFile(foldername);
            WriteFile(foldername, "Hello World");

            System.out.println("Program ends............");
        }
    }

    //jawadahamed055@gmail.com//
//https://github.com/usman001u/FileHandlingDemo.git
