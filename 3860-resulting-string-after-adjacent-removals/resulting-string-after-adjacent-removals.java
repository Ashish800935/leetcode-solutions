class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i);
            if(st.isEmpty() || (Math.abs(ch-st.peek())!=1 && Math.abs(ch-st.peek())!=25 )){
                st.push(ch);
            }
            else{
                st.pop();
            }
            i++;
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}