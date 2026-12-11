class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int j=0;j<operations.length;j++){
            int index = map.get(operations[j][0]);
            map.remove(nums[index],index);
            nums[index]=operations[j][1];
            map.put(nums[index],index);
        }
        return nums;
    }
}