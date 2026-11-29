class Solution {
    public void sortColors(int[] nums) {
        int left=0;
        int right=1;
        while(left<nums.length && right<nums.length){
            if(nums[left]==0){
                left++;
                right=left+1;

            }
            else{
                if(nums[right]==0){
                    nums[right]=nums[left];
                    nums[left]=0;
                    left++;
                }else{
                    right++;
                }
            }
        }
        right=left+1;
        while(left<nums.length && right<nums.length){
            if(nums[left]==1){
                left++;
                right=left+1;

            }
            else{
                if(nums[right]==1){
                    nums[right]=nums[left];
                    nums[left]=1;
                    left++;
                }else{
                    right++;
                }
            }
        }
        
    }
}