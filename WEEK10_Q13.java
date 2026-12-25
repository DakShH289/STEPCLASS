public class WEEK10_Q13 {

    public static int lowerBound(int[] scores, int low) {

        int left = 0;
        int right = scores.length;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (scores[mid] >= low) {
                right = mid;
            }
            else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static int upperBound(int[] scores, int high) {

        int left = 0;
        int right = scores.length;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (scores[mid] > high) {
                right = mid;
            }
            else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static int countInBand(int[] scores, int low, int high) {

        int start = lowerBound(scores, low);
        int end = upperBound(scores, high);

        return end - start;
    }

    public static void main(String[] args) {

        int[] scores = {35, 42, 42, 50, 58, 58, 58, 63, 71, 88};

        int low = 42;
        int high = 58;

        System.out.println(countInBand(scores, low, high));
    }
}