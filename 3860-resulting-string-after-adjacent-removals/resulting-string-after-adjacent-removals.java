class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }else if((ch=='a'&& st.peek()=='z') || (ch=='z' && st.peek()=='a')){
                st.pop();
            }else if(!st.isEmpty() && (ch-1==st.peek()|| ch+1==st.peek())){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder res=new StringBuilder();
        while(!st.isEmpty()){
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}