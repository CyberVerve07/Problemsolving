package array;

import java.util.Arrays;

// Move all zeroes to the end while keeping relative order of non-zero elements (O(n), O(1))
public class MoveZeroesToEnd {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};

        int writeIdx = 0; // next position for non-zero element
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[writeIdx];
                nums[writeIdx] = nums[i];
                nums[i] = temp;
                writeIdx++;
            }
        }

        System.out.println(Arrays.toString(nums)); // [1, 3, 12, 0, 0]
    }
}
