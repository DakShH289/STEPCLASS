import java.util.Scanner;

// Parent abstract class
abstract class Delivery {
    abstract double calculateFee(double weight, double distance, double customsFee);
}

// Standard Delivery
class Standard extends Delivery {
    double calculateFee(double weight, double distance, double customsFee) {
        return 5 + (0.50 * weight) + (0.10 * distance);
    }
}

// Express Delivery
class Express extends Delivery {
    double calculateFee(double weight, double distance, double customsFee) {
        return 15 + (1.00 * weight) + (0.20 * distance);
    }
}

// International Delivery
class International extends Delivery {
    double calculateFee(double weight, double distance, double customsFee) {
        return 25 + (2.00 * weight) + (0.50 * distance) + customsFee;
    }
}

// Main class
public class WEEK8_Q3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double total = 0;

        for (int i = 0; i < n; i++) {

            String type = sc.next();
            double weight = sc.nextDouble();
            double distance = sc.nextDouble();

            double customsFee = 0;

            if (type.equals("INTERNATIONAL")) {
                customsFee = sc.nextDouble();
            }

            Delivery d;

            if (type.equals("STANDARD")) {
                d = new Standard();
            }
            else if (type.equals("EXPRESS")) {
                d = new Express();
            }
            else {
                d = new International();
            }

            double fee = d.calculateFee(weight, distance, customsFee);

            System.out.printf("%s: %.2f%n", type, fee);

            total += fee;
        }

        System.out.printf("Total: %.2f%n", total);

        sc.close();
    }
}