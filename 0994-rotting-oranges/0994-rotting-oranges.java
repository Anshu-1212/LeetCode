class Solution {
    int[][]dir={{-1,0},{1,0},{0,-1},{0,1}};
    public int orangesRotting(int[][] grid) {
        Queue<int[]>q=new ArrayDeque<>();
        int n=grid.length;
        int m=grid[0].length,fresh=0,time=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0) return 0;
        while(!q.isEmpty()){
            int size=q.size();
            while(size-->0){
                int[]t=q.poll();
                int x=t[0],y=t[1];
                for(int[]d:dir){
                    int nx=x+d[0],ny=y+d[1];
                    if(nx<0 || ny<0 || nx>=n || ny>=m || grid[nx][ny]!=1) continue;
                    q.add(new int[]{nx,ny});
                    grid[nx][ny]=2;
                    fresh--;
                }
            }
            time++;
        }
        return fresh==0?time-1:-1;
    }
}