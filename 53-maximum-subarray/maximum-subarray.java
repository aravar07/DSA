class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int currSum = nums[0];
        int max = nums[0];
        if(n==1){
            return nums[0];
        }
        for(int i=1;i<n;i++){
            currSum = Math.max(nums[i], nums[i]+currSum);
            max = Math.max(max,currSum);
        }
        return max;
    }
}