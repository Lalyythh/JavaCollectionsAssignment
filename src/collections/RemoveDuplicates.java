package collections;
import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>();

        cities.add("Chennai");
        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Chennai");
        cities.add("Mumbai");

        HashSet<String> set = new HashSet<>(cities);

        System.out.println("Unique Cities: " + set);
    }
}