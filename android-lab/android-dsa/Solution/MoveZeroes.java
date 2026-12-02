import java.util.Arrays;

class MoveZeroes {

    public static void moveZeroes(int nums[]) {

        // 1,0,2,3,0,5
        // 1,2,3,5,0,0

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[j] != 0) {
                        int temp = nums[i];
                        nums[i] = nums[j];
                        nums[j] = temp;
                        break;
                    }
                }
            }

        }
    }

    public static void main(String[] args) {

        int nums[] = { 1, 2, 0, 1, 0, 2, 3, 4, 0, 5 };
        moveZeroes(nums);

        System.out.println(Arrays.toString(nums));

    }
}