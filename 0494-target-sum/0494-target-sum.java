
class Solution {

    int count = 0;

    public int findTargetSumWays(int[] nums, int target) {

        int sum = 0;

        solver(nums, target, sum, 0);

        return count;
    }

    private void solver(int[] nums, int target,
                        int sum, int i) {

        // Base condition
        if (i == nums.length) {
            if (sum == target) {
                count++;
            }
            return;
        }

        // Choice 1: Positive
        sum += nums[i];

        solver(nums, target, sum, i + 1);

        // Undo positive choice
        sum -= nums[i];


        // Choice 2: Negative
        sum -= nums[i];

        solver(nums, target, sum, i + 1);

        // Undo negative choice
        sum += nums[i];
    }
}
