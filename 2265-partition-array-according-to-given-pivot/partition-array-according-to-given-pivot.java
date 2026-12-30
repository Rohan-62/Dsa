class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int smaller=0;
        int equal=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot){
                smaller++;
            }else if(nums[i]==pivot){
                equal++;
            }
        }

        int s_idx=0;
        int e_idx=smaller;
        int b_idx=smaller+equal;

        int []result=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot){
                result[s_idx]=nums[i];
                s_idx++;
            }else if(nums[i]==pivot){
                result[e_idx]=nums[i];
                e_idx++;
            }else{
                result[b_idx]=nums[i];
                b_idx++;
            }
        }
        return result;
    }
}