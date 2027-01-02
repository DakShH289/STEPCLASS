import java.util.Scanner;

public class WEEK12_Q9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxSum = arr[0];

        for (int i = 0; i < n; i++) {

            int currentSum = 0;

            for (int j = i; j < n; j++) {

                currentSum += arr[j];

                maxSum = Math.max(maxSum, currentSum);
            }
        }

        System.out.println("Maximum Subarray Sum: " + maxSum);

        sc.close();
    }
}