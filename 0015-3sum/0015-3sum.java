class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();

        int i = 0;
        while(i < n){
            int j = i+1;
            int k = n-1;

            while(j < k){
                int sum = nums[i] + nums[j] + nums[k];

                if(sum < 0) j++;
                else if(sum > 0) k--;
                else{
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));

                    int jPrev = nums[j];
                    while(j < k && jPrev == nums[j]) j++;

                    int kPrev = nums[k];
                    while(k > j && kPrev == nums[k]) k--;
                }
            }

            int iPrev = nums[i];
            while(i < n && nums[i] == iPrev) i++;
        }

        return result;
    }
}