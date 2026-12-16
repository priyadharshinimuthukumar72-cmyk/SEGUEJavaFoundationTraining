package Day2;


public class MaximumEnrollments {
    public static void main(String[] args) {

        int[] enrollments = {2, 4, 3, 5, 1};

        int k = 3;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum = sum + enrollments[i];
        }

        int maxSum = sum;

        for (int i = k; i < enrollments.length; i++) {

            sum = sum + enrollments[i] - enrollments[i - k];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Maximum Enrollment: " + maxSum);
    }
}
