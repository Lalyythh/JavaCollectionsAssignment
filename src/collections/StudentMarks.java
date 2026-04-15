package collections;
import java.util.*;

public class StudentMarks {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("Lalith", 85);
        map.put("Rahul", 70);
        map.put("Arun", 90);
        map.put("Kiran", 60);
        map.put("Vijay", 78);

        System.out.println("Students:");
        for(String name : map.keySet()) {
            System.out.println(name);
        }

        System.out.println("Marks of Lalith: " + map.get("Lalith"));

        System.out.println("Above 75:");
        for(Map.Entry<String, Integer> e : map.entrySet()) {
            if(e.getValue() > 75) {
                System.out.println(e.getKey());
            }
        }
    }
}