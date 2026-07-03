package collectionframework;

import java.util.HashSet;

public class Hashset {

    public static void main(String[] args) {
    	
        HashSet<Object> set = new HashSet<Object>();
        set.add(11);
        set.add(23.78);
        set.add("Teja");
        set.add(true);
        set.add("Teja");
        set.add(11);
        set.add(67);
        System.out.println(set);
    }
}