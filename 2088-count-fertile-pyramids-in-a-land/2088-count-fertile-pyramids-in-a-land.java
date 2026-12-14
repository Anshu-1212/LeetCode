class Solution {
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int ans=0;
        int[][]dpu=new int[n][m];
        int[][]dpd=new int[n][m];
        for(int i=0;i<m;i++){
            dpu[n-1][i]=grid[n-1][i];
            dpd[0][i]=grid[0][i];
        }
        for(int i=1;i<n-1;i++){
            dpu[i][0]=grid[i][0];
            dpu[i][m-1]=grid[i][m-1];
            dpd[i][0]=grid[i][0];
            dpd[i][m-1]=grid[i][m-1];
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m-1;j++){
                if(grid[i][j]==1) dpd[i][j]=1+Math.min(dpd[i-1][j],Math.min(dpd[i-1][j-1],dpd[i-1][j+1]));
                if(dpd[i][j]>1) ans+=(dpd[i][j]-1);
            }
        }
        for(int i=n-2;i>=0;i--){
            for(int j=1;j<m-1;j++){
                if(grid[i][j]==1) dpu[i][j]=1+Math.min(dpu[i+1][j],Math.min(dpu[i+1][j-1],dpu[i+1][j+1]));
                if(dpu[i][j]>1) ans+=(dpu[i][j]-1);
            }
        }
        return ans;
    }
}