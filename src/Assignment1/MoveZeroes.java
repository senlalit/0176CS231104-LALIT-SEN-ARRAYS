package Assignment1;

import java.util.Arrays;

public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                // swap nums[i] with nums[j]
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }

    public static void main(String[] args) {
        MoveZeroes obj = new MoveZeroes();

        int[] nums = {0, 1, 0, 3, 12};
        obj.moveZeroes(nums);

        System.out.println(Arrays.toString(nums));
    }
}
