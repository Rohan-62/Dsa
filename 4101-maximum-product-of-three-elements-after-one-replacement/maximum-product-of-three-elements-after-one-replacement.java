class Solution {
    public long maxProduct(int[] nums) {
        long firstmax=0;
        long secondmax=0;
        for(int i=0;i<nums.length;i++){
            long curr=Math.abs(nums[i]);
            if(curr>firstmax){
                secondmax=firstmax;
                firstmax=curr;
            }else if(curr>secondmax){
                secondmax=curr;
            }
        }
        return firstmax*secondmax*100000;

    }
}