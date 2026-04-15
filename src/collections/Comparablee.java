package collections;
import java.util.*;

public class Comparablee {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Lalith", 50000));
        list.add(new Employee(2, "Arun", 30000));
        list.add(new Employee(3, "Rahul", 70000));

        // Sorting using Comparable
        Collections.sort(list);

        System.out.println("Sorted by Salary (Ascending):");
        for(Employee e : list) {
            System.out.println(e);
        }
    }
}
