```java
import java.util.Scanner;

// Interface
interface PaymentMode {
    double processPayment(double amount);
}

// Cash Payment
class CashPayment implements PaymentMode {

    public double processPayment(double amount) {
        return amount;
    }
}

// Card Payment
class CardPayment implements PaymentMode {

    public double processPayment(double amount) {
        return amount + (amount * 0.02);
    }
}

// UPI Payment
class UpiPayment implements PaymentMode {

    public double processPayment(double amount) {
        return amount;
    }
}

public class WEEK12_Q4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        PaymentMode[] payments = new PaymentMode[n];

        double total = 0;

        for (int i = 0; i < n; i++) {

            String mode = sc.next();
            double amount = sc.nextDouble();

            switch (mode) {

                case "Cash":
                    payments[i] = new CashPayment();
                    break;

                case "Card":
                    payments[i] = new CardPayment();
                    break;

                case "UPI":
                    payments[i] = new UpiPayment();
                    break;
            }

            double processed =
                payments[i].processPayment(amount);

            double fee = processed - amount;

            System.out.println(
                mode + ": amount " + amount +
                ", fee " + fee +
                ", processed " + processed
            );

            total += processed;
        }

        System.out.println("Total Amount Processed: " + total);

        sc.close();
    }
}
```