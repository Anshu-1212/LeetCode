class Solution {
    public int minDeletion(String s, int k) {
        int[]f=new int[26];
        int n=s.length();
        for(int i=0;i<n;i++) f[s.charAt(i)-'a']++;
        Arrays.sort(f);
        int i=25;
        while(k-->0) i--;
        int ans=0;
        while(i>=0){
            if(f[i]>0) ans+=f[i];
            else if (f[i]==0) break;
            i--;
        }
        return ans;
    }
}