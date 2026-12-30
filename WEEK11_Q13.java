public class WEEK11_Q12 {

    public static int firstBreak(int[] tokens) {

        for (int i = 1; i < tokens.length; i++) {

            if (tokens[i] < tokens[i - 1]) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] tokens = {10, 20, 30, 25, 40};

        System.out.println(firstBreak(tokens));
    }
}