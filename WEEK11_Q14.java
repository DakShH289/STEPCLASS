public class WEEK11_Q14 {

    public static int[] diceSort(int[] rolls) {

        int[] count = new int[7];

        // Step 1: Count occurrences of each dice number
        for (int i = 0; i < rolls.length; i++) {
            count[rolls[i]]++;
        }

        // Step 2: Print the counts
        for (int i = 1; i <= 6; i++) {
            System.out.println(i + " appeared " + count[i] + " times");
        }

        // Step 3: Build sorted array using counts
        int[] result = new int[rolls.length];

        int index = 0;

        for (int i = 1; i <= 6; i++) {

            for (int j = 0; j < count[i]; j++) {
                result[index] = i;
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] rolls = {4, 2, 6, 1, 2, 5, 4, 2};

        int[] sorted = diceSort(rolls);

        System.out.println("Sorted rolls:");

        for (int i = 0; i < sorted.length; i++) {
            System.out.print(sorted[i] + " ");
        }
    }
}