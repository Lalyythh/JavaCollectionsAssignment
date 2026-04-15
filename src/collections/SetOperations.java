package collections;
import java.util.*;

public class SetOperations {
    public static void main(String[] args) {

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);

        set2.add(3);
        set2.add(4);
        set2.add(5);
        set2.add(6);

        HashSet<Integer> common = new HashSet<>(set1);
        common.retainAll(set2);

        HashSet<Integer> unique = new HashSet<>(set1);
        unique.removeAll(set2);

        System.out.println("Common: " + common);
        System.out.println("Unique in Set1: " + unique);
    }
}
