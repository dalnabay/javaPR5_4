import java.util.Arrays;

public class ComparableTest {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Petr", 103),
            new Student("Anna", 101),
            new Student("Maria", 102)
        };

        Arrays.sort(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
