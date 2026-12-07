class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int i=2;
        int j=2;//current no
        while(j<n){
            if(i<2||nums[j]!=nums[i-2]){
                nums[i]=nums[j];
                i++;
                j++;
            }
            else if(nums[j]==nums[i-2]){
                j++;
            }
            else{
                return nums.length;
            }
        }
        return i;
    }
}