class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();

        int nums[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        helper(nums, k, n, result, sublist, 0);

        return result;
    }
    private void helper(int[] nums, int k, int t, List<List<Integer>> result, List<Integer> sublist, int i){
        if(sublist.size() == k && t == 0){
            result.add(new ArrayList<>(sublist));
            return;
        }
        else if(i == nums.length || t < 0) return;

        sublist.add(nums[i]);
        helper(nums, k, t-nums[i], result, sublist, i+1);

        sublist.remove(sublist.size()-1);
        helper(nums, k, t, result, sublist, i+1);
    }
}