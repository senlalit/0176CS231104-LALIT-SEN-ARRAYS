package Assignment1;

import java.util.*;

public class MajorityElement {

    public static List<Integer> majorityElement(int[] nums) {
        int count1 = 0, count2 = 0;
        Integer candidate1 = null, candidate2 = null;

        // Step 1: Find candidates
        for (int num : nums) {
            if (candidate1 != null && num == candidate1) {
                count1++;
            }
            else if (candidate2 != null && num == candidate2) {
                count2++;
            }
            else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            }
            else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Step 2: Verify candidates
        count1 = 0;
        count2 = 0;

        for (int num : nums) {
            if (candidate1 != null && num == candidate1) count1++;
            else if (candidate2 != null && num == candidate2) count2++;
        }

        List<Integer> result = new ArrayList<>();

        if (candidate1 != null && count1 > nums.length / 3) result.add(candidate1);
        if (candidate2 != null && count2 > nums.length / 3) result.add(candidate2);

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 3, 3, 2, 2, 2};

        List<Integer> result = majorityElement(nums);

        System.out.println("Majority elements (> n/3): " + result);
    }
}