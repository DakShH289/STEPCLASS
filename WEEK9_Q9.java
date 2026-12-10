import java.util.Scanner;

abstract class Cab {
    double rate;

    Cab(double rate) {
        this.rate = rate;
    }

    // Common minimum fare rule
    double calculateFare(double km) {
        double fare = km * rate;

        if (fare < 100) {
            fare = 100;
        }

        return fare;
    }
}

// Interface for cabs that support night service
interface NightService {
    double nightFare(double fare);
}

class Mini extends Cab {
    Mini() {
        super(10);
    }
}

class Sedan extends Cab implements NightService {
    Sedan() {
        super(14);
    }

    public double nightFare(double fare) {
        return fare * 1.20;
    }
}

class SUV extends Cab implements NightService {
    SUV() {
        super(18);
    }

    public double nightFare(double fare) {
        return fare * 1.20;
    }
}

public class WEEK9_Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double total = 0;

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            double km = sc.nextDouble();
            String time = sc.next();

            Cab cab = null;

            if (type.equalsIgnoreCase("MINI")) {
                cab = new Mini();
            }
            else if (type.equalsIgnoreCase("SEDAN")) {
                cab = new Sedan();
            }
            else if (type.equalsIgnoreCase("SUV")) {
                cab = new SUV();
            }

            // Reject mini night trips
            if (time.equalsIgnoreCase("NIGHT") &&
                !(cab instanceof NightService)) {

                System.out.println("MINI: night service not available");
                continue;
            }

            double fare = cab.calculateFare(km);

            // Apply night charge if applicable
            if (time.equalsIgnoreCase("NIGHT")) {
                NightService nightCab = (NightService) cab;
                fare = nightCab.nightFare(fare);
            }

            System.out.printf("%s: %.2f%n", type, fare);

            total += fare;
        }

        System.out.printf("Total: %.2f%n", total);

        sc.close();
    }
}