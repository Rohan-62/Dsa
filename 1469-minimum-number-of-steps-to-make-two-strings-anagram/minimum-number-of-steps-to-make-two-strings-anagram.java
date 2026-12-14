class Solution {
    public int minSteps(String s, String t) {
        int []arr=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            arr[ch-'a']+=1;
        }
        int res=0;
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(arr[ch-'a']<=0){
                res++;
            }else{
                arr[ch-'a']-=1;
            }
        }
        return res;
    }
}