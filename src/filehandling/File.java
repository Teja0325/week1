package filehandling;

import java.io.FileWriter;
import java.util.Scanner;

public class File {

    public static void main(String[] args) {

        try {

            java.io.File f = new java.io.File("sample.txt");

            if (f.createNewFile()) {
                System.out.println("File Created Successfully");
            } else {
                System.out.println("File Already Exists");
            }

            FileWriter fw = new FileWriter(f);
            fw.write("Welcome to Java File Handling");
            fw.close();

            System.out.println("Data Written Successfully");

            Scanner sc = new Scanner(f);

            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }

            sc.close();

            if (f.delete()) {
                System.out.println("File Deleted Successfully");
            } else {
                System.out.println("Unable to Delete File");
            }

        } catch (Exception e) {
            System.out.println(e);
            
        }
    }
}
