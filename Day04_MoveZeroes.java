// Day 04 - LeetCode 283: Move Zeroes
// Time Complexity: O(n) | Space Complexity: O(1)
class Solution {
    public void moveZeroes(int[] nums) {
        int position = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[position] = nums[i];
                position++;
            }
        }

        while (position < nums.length) {
            nums[position] = 0;
            position++;
        }
    }
}
