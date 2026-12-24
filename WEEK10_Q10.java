import java.util.Scanner;

class Student {
    String name;
    int[] marks = new int[3];

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double calculateAverage() {
        int sum = 0;

        for (int i = 0; i < 3; i++) {
            sum += marks[i];
        }

        return sum / 3.0;
    }

    char calculateGrade() {
        double avg = calculateAverage();

        if (avg >= 75) {
            return 'B';
        } 
        else if (avg >= 60) {
            return 'C';
        } 
        else if (avg >= 40) {
            return 'D';
        } 
        else {
            return 'F';
        }
    }

    void displayResult() {
        double avg = calculateAverage();

        System.out.printf("%s: Average %.1f, Grade %c%n",
                name.toUpperCase(), avg, calculateGrade());
    }
}

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            String name = sc.next();

            int[] marks = new int[3];

            for (int i = 0; i < 3; i++) {
                marks[i] = sc.nextInt();
            }

            Student s = new Student(name, marks);
            s.displayResult();
        }

        sc.close();
    }
}