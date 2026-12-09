import java.util.Scanner;

abstract class Ticket {
    int count;

    static final double CONVENIENCE_FEE = 20.0;

    Ticket(int count) {
        this.count = count;
    }

    abstract double calculatePrice();

    double calculateAmount() {
        return (calculatePrice() + CONVENIENCE_FEE) * count;
    }
}

class Regular extends Ticket {
    Regular(int count) {
        super(count);
    }

    double calculatePrice() {
        return 150.0;
    }
}

class Premium extends Ticket {
    Premium(int count) {
        super(count);
    }

    double calculatePrice() {
        return 250.0;
    }
}

class Recliner extends Ticket {
    Recliner(int count) {
        super(count);
    }

    double calculatePrice() {
        return 400.0;
    }
}

public class WEEK9_Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Ticket[] tickets = new Ticket[n];

        for (int i = 0; i < n; i++) {
            String seat = sc.next();
            int count = sc.nextInt();

            if (seat.equalsIgnoreCase("REGULAR")) {
                tickets[i] = new Regular(count);
            }
            else if (seat.equalsIgnoreCase("PREMIUM")) {
                tickets[i] = new Premium(count);
            }
            else if (seat.equalsIgnoreCase("RECLINER")) {
                tickets[i] = new Recliner(count);
            }
        }

        double total = 0;

        for (int i = 0; i < n; i++) {
            double amount = tickets[i].calculateAmount();

            System.out.printf("%s: %.2f%n",
                tickets[i].getClass().getSimpleName().toUpperCase(), amount);

            total += amount;
        }

        System.out.printf("Total: %.2f%n", total);

        sc.close();
    }
}