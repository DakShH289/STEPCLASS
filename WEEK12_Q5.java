import java.util.Scanner;

public class WEEK12_Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] rainfall = new double[7];

        double total = 0;
        double max = -1;
        int wettestDay = 0;
        int dryDays = 0;

        // Input rainfall for 7 days
        for (int i = 0; i < 7; i++) {
            rainfall[i] = sc.nextDouble();

            total += rainfall[i];

            if (rainfall[i] > max) {
                max = rainfall[i];
                wettestDay = i + 1;
            }

            if (rainfall[i] == 0) {
                dryDays++;
            }
        }

        double average = total / 7;

        // Display daily rainfall
        System.out.print("Rainfall (mm): ");
        for (int i = 0; i < 7; i++) {
            System.out.print(rainfall[i] + " ");
        }

        System.out.println("\nTotal Rainfall: " + total + " mm");
        System.out.printf("Average Rainfall: %.2f mm%n", average);
        System.out.println("Wettest Day: Day " + wettestDay + " (" + max + " mm)");
        System.out.println("Total Dry Days: " + dryDays);

        sc.close();
    }
}