class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int k=0,n=s.length();
        for(String word:words){
            int m=word.length();
            for(int i=0;i<m;i++){
                if(k==n || s.charAt(k++)!=word.charAt(i)) return false;
            }
            if(k==n) return true;
        }
        return k==n;
    }
}