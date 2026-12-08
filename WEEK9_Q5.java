import java.util.Scanner;

abstract class Booking {
    int distance;
    static final double BOOKING_FEE = 50.0;

    Booking(int distance) {
        this.distance = distance;
    }

    abstract double calculateFare();

    double calculateTotal() {
        return calculateFare() + BOOKING_FEE;
    }
}

class Bus extends Booking {
    Bus(int distance) {
        super(distance);
    }

    double calculateFare() {
        return distance * 2.0;
    }
}

class Train extends Booking {
    Train(int distance) {
        super(distance);
    }

    double calculateFare() {
        return distance * 1.5;
    }
}

class Flight extends Booking {
    Flight(int distance) {
        super(distance);
    }

    double calculateFare() {
        return 2500 + (distance * 4.0);
    }
}

public class WEEK9_Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Booking[] bookings = new Booking[n];
        String[] modes = new String[n];

        for (int i = 0; i < n; i++) {
            modes[i] = sc.next();
            int distance = sc.nextInt();

            if (modes[i].equalsIgnoreCase("BUS")) {
                bookings[i] = new Bus(distance);
            }
            else if (modes[i].equalsIgnoreCase("TRAIN")) {
                bookings[i] = new Train(distance);
            }
            else if (modes[i].equalsIgnoreCase("FLIGHT")) {
                bookings[i] = new Flight(distance);
            }
        }

        for (int i = 0; i < n; i++) {
            double total = bookings[i].calculateTotal();

            System.out.printf("%s: %.2f%n", modes[i], total);
        }

        sc.close();
    }
}