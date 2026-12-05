class Solution {
    public String resultingString(String s) {
        Stack<Integer>st=new Stack<>();
        int n=s.length();
        st.push(s.charAt(0)-'a');
        for(int i=1;i<n;i++){
            int y=s.charAt(i)-'a';
            if(st.isEmpty()){
                st.push(y);
                continue;
            }
            int x=st.peek();
            if(x==((y+1)%26) || x==((y-1+26)%26)) st.pop();
            else st.push(y);
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()) sb.append((char)(st.pop()+'a'));
        return sb.reverse().toString();
    }
}