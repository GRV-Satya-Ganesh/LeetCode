class Solution {
    public List<List<Integer>> permute(int[] nums) {
        boolean[] arr = new boolean[nums.length];
        List<Integer> sublist = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        helper(nums, arr, sublist, result);

        return result;
    }

    private void helper(int[] nums, boolean[] arr, List<Integer> sublist, List<List<Integer>> result){
        if(sublist.size() == nums.length){
            result.add(new ArrayList<>(sublist));
            return;
        }

        for(int i = 0; i < arr.length; i++){
            if(arr[i]) continue;
            arr[i] = true;
            sublist.add(nums[i]);
            helper(nums, arr, sublist, result);
            
            arr[i] = false;
            sublist.remove(sublist.size()-1);
        }
    }
}