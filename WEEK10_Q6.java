import java.util.Scanner;

public class WEEK10_Q6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {

            int num = sc.nextInt();

            boolean isPrime = true;

            for (int i = 2; i <= Math.sqrt(num); i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(num + " is prime");
            }
            else {
                System.out.println(num + " is not prime");
            }
        }

        sc.close();
    }
}