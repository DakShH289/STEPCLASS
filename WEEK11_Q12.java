public class WEEK11_Q12 {

    public static int prizeTable(int[] marks) {

        int n = marks.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {

            int maxIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (marks[j] > marks[maxIndex]) {
                    maxIndex = j;
                }
            }

            if (maxIndex != i) {

                int temp = marks[i];
                marks[i] = marks[maxIndex];
                marks[maxIndex] = temp;

                swaps++;
            }
        }

        return swaps;
    }

    public static void main(String[] args) {

        int[] marks = {45, 80, 30, 90, 60};

        int totalSwaps = prizeTable(marks);

        System.out.println("Sorted marks: " + java.util.Arrays.toString(marks));
        System.out.println("Total swaps: " + totalSwaps);
    }
}