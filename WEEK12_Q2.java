```java
import java.util.*;

class Student {

    private String name;
    private int a, b, c;

    Student(String name) {
        this.name = name;
    }

    // Accept marks only if they are between 0 and 100
    boolean setMarks(int a, int b, int c) {

        if (a < 0 || a > 100 ||
            b < 0 || b > 100 ||
            c < 0 || c > 100) {
            return false;
        }

        this.a = a;
        this.b = b;
        this.c = c;

        return true;
    }

    int getTotal() {
        return a + b + c;
    }

    double getAverage() {
        return getTotal() / 3.0;
    }

    char getGrade() {

        double avg = getAverage();

        if (avg >= 80)
            return 'A';
        else if (avg >= 70)
            return 'B';
        else if (avg >= 60)
            return 'C';
        else if (avg >= 40)
            return 'D';
        else
            return 'F';
    }

    @Override
    public String toString() {

        return name +
               " total=" + getTotal() +
               " avg=" + String.format("%.2f", getAverage()) +
               " grade=" + getGrade();
    }

    String getName() {
        return name;
    }
}

public class WEEK12_Q2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Student> students = new ArrayList<>();

        // Input students
        for (int i = 0; i < n; i++) {

            String name = sc.next();
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            Student s = new Student(name);

            if (s.setMarks(a, b, c)) {
                students.add(s);
            }
            else {
                System.out.println(name +
                    " skipped: marks must be 0 to 100");
            }
        }

        // Bubble Sort in descending order of total
        int passes = 0;

        for (int i = 0; i < students.size() - 1; i++) {

            boolean swapped = false;
            passes++;

            for (int j = 0; j < students.size() - 1 - i; j++) {

                if (students.get(j).getTotal() <
                    students.get(j + 1).getTotal()) {

                    Student temp = students.get(j);

                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);

                    swapped = true;
                }
            }

            // Stop if no swapping happened
            if (!swapped) {
                break;
            }
        }

        // Print ranked report card
        for (int i = 0; i < students.size(); i++) {

            System.out.println((i + 1) + ". " +
                               students.get(i));
        }

        System.out.println("Sorted in " + passes + " passes");

        sc.close();
    }
}
```