class Solution {
    int[][]dir={{-1,0},{1,0},{0,-1},{0,1}};
    public int maxDistance(int[][] grid) {
        int n=grid.length;
        Queue<int[]>q=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1) q.add(new int[]{i,j});
            }
        }
        if(q.size()==n*n) return -1;
        int ans=0;
        while(!q.isEmpty()){
            int s=q.size();
            while(s-->0){
                int[]t=q.poll();
                int x=t[0],y=t[1];
                for(int[]d:dir){
                    int nx=x+d[0],ny=y+d[1];
                    if(nx<0 || ny<0 || nx>=n || ny>=n || grid[nx][ny]==1) continue;
                    q.add(new int[]{nx,ny});
                    grid[nx][ny]=1;
                }
            }
            ans++;
        }
        return ans-1;
    }
}