import java.util.Arrays;

public class RotateArray {

    public static int[] rotateArray(int nums[], int k) {

        int newArr[] = new int[nums.length];
        int j = 0;

        for (int i = nums.length - 1; i >= nums.length - k; i--) {
            newArr[j] = nums[i];
            j++;
        }

        for (int i = 0; i < nums.length - k; i++) {
            newArr[j] = nums[i];
            j++;
        }

        return newArr;
    }

    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 4, 5, 6, 7 };

        // 4,5,6,7,1,2,3,4
        int k = 3;

        int result[] = rotateArray(nums, k);
        System.out.println(Arrays.toString(result));

    }
}