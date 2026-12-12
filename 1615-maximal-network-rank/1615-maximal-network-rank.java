class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
        int[]deg=new int[n];
        boolean[][]adj=new boolean[n][n];
        for(int[]r:roads){
            adj[r[0]][r[1]]=true;
            adj[r[1]][r[0]]=true;
            deg[r[0]]++;
            deg[r[1]]++;
        }
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j) continue;
                if(adj[i][j]) ans=Math.max(ans,deg[i]+deg[j]-1);
                else ans=Math.max(ans,deg[i]+deg[j]);
            }
        }
        return ans;
    }
}