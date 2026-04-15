package collections;
import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Lalith");
        students.add("Rahul");
        students.add("Arun");
        students.add("Kiran");
        students.add("Vijay");

        System.out.println("Student Names:");
        for(String s : students) {
            System.out.println(s);
        }

        System.out.println("Total Students: " + students.size());
    }
}