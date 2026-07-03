package collectionframework;
import java.util.HashMap;
import java.util.Map;

public class Hashmap {
public static void main(String[] args) {
		
		Map<String,Integer> map = new HashMap<String,Integer>();
		map.put("Dhoni", 90);
		map.put("Jadeja", 85);
		map.put("Virat", 99);
		map.put("sachin", 90);
		map.put("Virat", 86);
		
		System.out.println(map.containsKey("Virat"));
		System.out.println(map.containsValue(100));
		System.out.println(map.keySet());
		System.out.println(map);
}

}
