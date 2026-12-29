class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int[]e:edges){
            int u=e[0],v=e[1];
            adj.get(u).add(v);
        }
        int[]dp=new int[1<<n];
        Arrays.fill(dp,-1);
        return helper(adj,score,0,dp);
    }

    public int helper(List<List<Integer>>adj,int[]score,int mask,int[]dp){
        if(dp[mask]!=-1) return dp[mask];
        int n=adj.size();
        int c=1;
        int[]deg=new int[n];
        for(int i=0;i<n;i++){
            if(((1<<i)&mask)==0){
                for(int a:adj.get(i)){
                    deg[a]++;
                }
            }
            else c++;
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(deg[i]==0 && ((1<<i)&mask)==0){
                int val=helper(adj,score,(mask | (1<<i)),dp);
                int x=c*score[i]+val;
                ans=Math.max(ans,x);
            }
        }
        return dp[mask]=ans;
    }
}