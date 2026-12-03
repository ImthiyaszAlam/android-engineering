import java.util.Arrays;

public class ProductExceptSelf {

    public static int[] printProduct(int nums[]) {
        int product[] = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {

            int products = 1;

            for (int j = 0; j < nums.length; j++) {

                if (i != j) {
                    products *= nums[j];
                }
                product[i] = products;
            }

        }
        return product;
    }

    public static void main(String[] args) {
        int num[] = { 1, 2, 3, 4 };
        int result[] = printProduct(num);
        System.out.println(Arrays.toString(result));

    }
}