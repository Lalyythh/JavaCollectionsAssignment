package collections;
import java.util.*;

public class SortNumbers {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(45);
        list.add(12);
        list.add(89);
        list.add(23);
        list.add(67);

        Collections.sort(list);
        System.out.println("Ascending: " + list);

        list.sort(Collections.reverseOrder());
        System.out.println("Descending: " + list);
    }
}