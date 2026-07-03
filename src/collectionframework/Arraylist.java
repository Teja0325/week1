package collectionframework;

import java.util.ArrayList;
import java.util.List;

public class Arraylist {

    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        String c1 = "charan - 9876543210";
        String c2 = "teja - 890765410";
        String c3 = "rahul - 98765443321";
        list.add(c1);
        list.add(c2);
        list.add(c3);
        System.out.println("1. Add Mobile Number");
        System.out.println("Mobile number added successfully..!!");
        System.out.println("2. Delete Mobile Number");
        list.remove(c1);
        System.out.println("Contact deleted successfully");
        System.out.println("3. Search Mobile Number");
        System.out.println("Searching for teja");
        System.out.println(c2);
        System.out.println("4. Display Mobile Numbers");
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println("5. Exit");
        System.out.println("Program Ended");
    }
}
