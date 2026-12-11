class Solution {
    public int findJudge(int n, int[][] trust) {
        int[]deg=new int[n+1];
        for(int[]e:trust){
            int u=e[0],v=e[1];
            deg[u]--;
            deg[v]++;
        }
        for(int i=1;i<=n;i++){
            if(deg[i]==n-1) return i;
        }
        return -1;
    }
}