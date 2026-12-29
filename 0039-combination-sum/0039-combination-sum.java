class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
       List<List<Integer>> result = new ArrayList<>();
       List<Integer> sublist = new ArrayList<>();

       helper(candidates, 0, result, sublist, target);

       return result;
    }

    private void helper(int[] nums, int i, List<List<Integer>> result, List<Integer> sublist, int t){
        if(t == 0){
            result.add(new ArrayList<>(sublist));
            return;
        }
        else if(t < 0 || i >= nums.length){
            return;
        }

        sublist.add(nums[i]);
        helper(nums, i, result, sublist, t-nums[i]);

        sublist.remove(sublist.size()-1);
        helper(nums, i+1, result, sublist, t);
    }
}