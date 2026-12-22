class Solution {
    public int minDistance(String a, String b) {
        int n=a.length(),m=b.length();
        if(n==0) return m;
        if(m==0) return n;
        int[][]dp=new int[n+1][m+1];
        for(int i=1;i<=n;i++) dp[i][0]=i;
        for(int i=1;i<=m;i++) dp[0][i]=i;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(a.charAt(i-1)==b.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    int ins=dp[i][j-1];
                    int del=dp[i-1][j];
                    int rep=dp[i-1][j-1];
                    dp[i][j]=1+Math.min(ins,Math.min(del,rep));
                }
            }
        }
        return dp[n][m];
    }
}