class Solution {
    public int numberOfBeams(String[] bank) {
        int firstrow=0;
        int res=0;
        for(int i=0;i<bank.length;i++){
            String row=bank[i];
            int count=0;
            for(int j=0;j<row.length();j++){
                    if(row.charAt(j)=='1'){
                        count++;
              }
                
            }
            if(firstrow==0){
                firstrow=count;
            }else if(count>0){
                res+=firstrow*count;;
                firstrow=count;
            }
        }
        return res;
    }
}