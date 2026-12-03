import java.util.Arrays;

public class MaximumSubarray {

    public static int maxSum(int nums[]) {

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i; j < nums.length; j++) {

                int currentSum = 0;

                for (int k = i; k <= j; k++) {
                    currentSum += nums[k];
                    maxSum = Math.max(maxSum, currentSum);
                }
            }
        }

        return maxSum;

    }

    public static int printMaxSum(int nums[]) {

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i; j < nums.length; j++) {

                int currentArraySum = 0;

                for (int k = i; k <= j; k++) {
                    currentArraySum += nums[k];
                    maxSum = Math.max(currentArraySum, maxSum);
                }
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int nums[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println(maxSum(nums));
    }

}