class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solver(nums, target, 0, 0, 0);
    }

    private int solver(int[] nums, int target, int count, int sum, int i){
        if(i == nums.length){
            return (sum == target) ? 1 : 0;
        }

        int count1 = solver(nums, target, count, (sum + nums[i]), i+1);
        
        int count2 = solver(nums, target, count, (sum - nums[i]), i+1);

        return (count1 + count2);
    }
}