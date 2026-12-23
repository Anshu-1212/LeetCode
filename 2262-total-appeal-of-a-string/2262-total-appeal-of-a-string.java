class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long[][]dp=new long[n+1][26];
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=1;i<=n;i++){
            int ch=s.charAt(i-1)-'a';
            map.put(ch,i);      //index+1 krke direct jaa rha map mein
            for(int j=0;j<26;j++){
                dp[i][j]=dp[i-1][j]+map.getOrDefault(j,0);
            }
        }
        long ans=0;
        for(int i=0;i<26;i++) ans+=dp[n][i];
        return ans;
    }
}