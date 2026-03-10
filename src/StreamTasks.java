import java.util.*;
import java.util.stream.*;

public class StreamTasks {

    public static void main(String[] args) {

        // Data for the code
        List<Integer> numbers = Arrays.asList(5, 2, 8, 3, 2, 10, 8, 7);
        List<String> words = Arrays.asList("apple", "banana", "avocado", "grape", "apricot");

        List<Student> students = Arrays.asList(
                new Student("Alice", "CS-1", 3.8),
                new Student("Bob", "CS-1", 3.2),
                new Student("Charlie", "CS-2", 3.9),
                new Student("Diana", "CS-2", 3.4),
                new Student("Eve", "CS-3", 3.7)
        );

        // 1. Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("Even numbers: " + evenNumbers);


        // 2️. Convert strings to uppercase
        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("Uppercase: " + upper);


        // 3. Count strings starting with letter 'a'
        long countA = words.stream()
                .filter(w -> w.startsWith("a"))
                .count();
        System.out.println("Words starting with 'a': " + countA);


        // 4️. Sort numbers descending
        List<Integer> sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Sorted descending: " + sortedDesc);


        // 5️. Find max and min
        int max = numbers.stream().max(Integer::compare).get();
        int min = numbers.stream().min(Integer::compare).get();
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);


        // 6️. Remove duplicates
        List<Integer> unique = numbers.stream()
                .distinct()
                .toList();
        System.out.println("Unique numbers: " + unique);


        // 7️. Concatenate strings with commas
        String joined = words.stream()
                .collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);


        // 8️. Group students by group
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));
        System.out.println("Grouped students: " + grouped);


        // 9️. Average GPA
        double avgGpa = students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0);
        System.out.println("Average GPA: " + avgGpa);


        // 10. First 3 students with GPA > 3.5
        List<Student> topStudents = students.stream()
                .filter(s -> s.getGpa() > 3.5)
                .limit(3)
                .toList();
        System.out.println("First 3 students with GPA > 3.5: " + topStudents);


        // 11. Count students with GPA > 3.5
        long countHighGpa = students.stream()
                .filter(s -> s.getGpa() > 3.5)
                .count();
        System.out.println("Students with GPA > 3.5: " + countHighGpa);
    }
}