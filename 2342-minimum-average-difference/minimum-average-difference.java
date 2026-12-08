class Solution {
    public int minimumAverageDifference(int[] nums) {
        long prefixsum[]=new long[nums.length];
        int n=nums.length;
        long sum=0;
        long minavg=Integer.MAX_VALUE;
        int minavgidx=-1;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            prefixsum[i]=sum;
        }
        long currsum=0;
        for(int i=1;i<nums.length;i++){
            currsum=prefixsum[i-1];
            long curravg=currsum/i;
            long remavg=(sum-currsum)/(n-i);
            long diff=Math.abs(remavg-curravg);
            if(diff<minavg){
                minavg=diff;
                minavgidx=i-1;
            }
            
        }
        if(sum==0){
            return 0;
        }
        if((sum/n)<minavg){
            return n-1;
        }
        return minavgidx;


    }
}