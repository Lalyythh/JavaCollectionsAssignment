package collections;
import java.util.*;

public class RemoveEven {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 1; i <= 10; i++) {
            list.add(i);
        }

        list.removeIf(n -> n % 2 == 0);

        System.out.println("Remaining Numbers: " + list);
    }
}