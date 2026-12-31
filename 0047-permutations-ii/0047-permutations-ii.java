class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();
        boolean[] arr = new boolean[nums.length];

        Arrays.sort(nums);
        helper(nums,arr, result, sublist);

        return result;
    }

    private void helper(int[] nums, boolean[] arr, List<List<Integer>> result, List<Integer> sublist){
        if(sublist.size() == nums.length){
            result.add(new ArrayList<>(sublist));
            return;
        }

        for(int i = 0; i < arr.length; i++){
            if(arr[i]) continue;

            arr[i] = true;
            sublist.add(nums[i]);

            helper(nums, arr, result, sublist);

            sublist.remove(sublist.size()-1);
            arr[i] = false;

            while(i < nums.length-1 && nums[i] == nums[i+1]) i++;
        }
    }
}