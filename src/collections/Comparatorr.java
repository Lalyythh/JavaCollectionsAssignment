package collections;

import java.util.*;

public class Comparatorr {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Lalith", 50000));
        list.add(new Employee(2, "Arun", 30000));
        list.add(new Employee(3, "Rahul", 70000));

        list.sort(Comparator.comparing(e -> e.name));
        System.out.println("Sort by Name:");
        list.forEach(System.out::println);

        list.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("Sort by Salary Desc:");
        list.forEach(System.out::println);
    }
}
