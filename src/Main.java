import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String group;
    double gpa;

    Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    public String toString() {
        return name + " (" + group + ", " + gpa + ")";
    }
}

public class Main {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8);
        List<Integer> evens = nums.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(evens);

        List<String> words = Arrays.asList("apple", "banana", "orange");
        List<String> upper = words.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(upper);

        long countA = words.stream().filter(w -> w.startsWith("a")).count();
        System.out.println(countA);

        List<Integer> sorted = nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sorted);

        int max = nums.stream().max(Integer::compare).get();
        int min = nums.stream().min(Integer::compare).get();
        System.out.println(max);
        System.out.println(min);

        List<Integer> numsWithDup = Arrays.asList(1,2,2,3,3,4,5);
        List<Integer> unique = numsWithDup.stream().distinct().collect(Collectors.toList());
        System.out.println(unique);

        String joined = words.stream().collect(Collectors.joining(", "));
        System.out.println(joined);

        List<Student> students = Arrays.asList(
                new Student("Emir","A",3.7),
                new Student("Islam","B",3.2),
                new Student("Amir","A",3.8),
                new Student("Azamat","B",3.9),
                new Student("Eldar","A",3.6)
        );

        Map<String, List<Student>> grouped = students.stream().collect(Collectors.groupingBy(s -> s.group));
        System.out.println(grouped);

        double avgGpa = students.stream().mapToDouble(s -> s.gpa).average().orElse(0);
        System.out.println(avgGpa);

        List<Student> first3 = students.stream().filter(s -> s.gpa > 3.5).limit(3).collect(Collectors.toList());
        System.out.println(first3);

        long count = students.stream().filter(s -> s.gpa > 3.5).count();
        System.out.println(count);
    }
}