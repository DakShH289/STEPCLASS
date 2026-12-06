import java.util.Scanner;

// Parent abstract class
abstract class Payment {
    abstract double calculateAmount(double amount);
}

// Card payment
class Card extends Payment {
    double calculateAmount(double amount) {
        return amount + (amount * 0.02);
    }
}

// Wallet payment
class Wallet extends Payment {
    double calculateAmount(double amount) {
        return amount + (amount * 0.01);
    }
}

// Bank transfer
class BankTransfer extends Payment {
    double calculateAmount(double amount) {
        return amount;
    }
}

// Main class
public class WEEK8_Q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double total = 0;

        for (int i = 0; i < n; i++) {

            String type = sc.next();
            double amount = sc.nextDouble();

            Payment p;

            if (type.equals("CARD")) {
                p = new Card();
            }
            else if (type.equals("WALLET")) {
                p = new Wallet();
            }
            else {
                p = new BankTransfer();
            }

            double adjustedAmount = p.calculateAmount(amount);

            System.out.printf("%s: %.2f%n", type, adjustedAmount);

            total += adjustedAmount;
        }

        System.out.printf("Total: %.2f%n", total);

        sc.close();
    }
}