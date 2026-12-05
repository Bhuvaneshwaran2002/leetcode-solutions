class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            boolean poped=false;
            if(!st.isEmpty() && ((Math.abs(ch-st.peek())==1 )|| (ch=='a' && st.peek()=='z') || (ch=='z' && st.peek()=='a')) ){
                st.pop();
                poped=true;
            }
            if(!poped){
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}