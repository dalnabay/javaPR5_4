public class Student implements Comparable<Student> {
    private String name;
    private int iDNumber;

    public Student(String name, int iDNumber) {
        this.name = name;
        this.iDNumber = iDNumber;
    }

    public int compareTo(Student other) {
        return name.compareTo(other.name);
    }

    public String toString() {
        return name + " " + iDNumber;
    }
}
