class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();

        Arrays.sort(nums);
        helper(nums, result, sublist, 0);

        return result;
    }

    private void helper(int[] nums, List<List<Integer>> result, List<Integer> sublist, int i){
        if(i == nums.length){
            result.add(new ArrayList<>(sublist));
            return;
        }

        sublist.add(nums[i]);
        helper(nums, result, sublist, i+1);

        sublist.remove(sublist.size()-1);

        // preventing duplicates
        while(i < nums.length - 1 && nums[i] == nums[i+1]) i++;

        helper(nums, result, sublist, i+1);
    }
}