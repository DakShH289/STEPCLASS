import java.util.Scanner;

abstract class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    abstract double calculateFee();
}

interface BusUser {
    double TRANSPORT_FEE = 12000.0;
}

class DayScholar extends Student implements BusUser {
    DayScholar(String name) {
        super(name);
    }

    double calculateFee() {
        return 40000 + TRANSPORT_FEE;
    }
}

class Hosteller extends Student {
    Hosteller(String name) {
        super(name);
    }

    double calculateFee() {
        return 40000 + 60000;
    }
}

class Scholar extends Student implements BusUser {
    Scholar(String name) {
        super(name);
    }

    double calculateFee() {
        return 20000 + TRANSPORT_FEE;
    }
}

public class WEEK9_Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String name = sc.next();

            if (type.equalsIgnoreCase("DAY_SCHOLAR")) {
                students[i] = new DayScholar(name);
            }
            else if (type.equalsIgnoreCase("HOSTELLER")) {
                students[i] = new Hosteller(name);
            }
            else if (type.equalsIgnoreCase("SCHOLAR")) {
                students[i] = new Scholar(name);
            }
        }

        double total = 0;

        for (int i = 0; i < n; i++) {
            double fee = students[i].calculateFee();

            System.out.printf("%s: %.2f%n", students[i].name, fee);

            total += fee;
        }

        System.out.printf("Total Collected: %.2f%n", total);

        sc.close();
    }
}