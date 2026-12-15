class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<int[]>l=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1 && ((i-1<0) || (i-1>=0 && land[i-1][j]==0)) && ((j-1<0) || (j-1>=0 && land[i][j-1]==0))){
                    int[]a=new int[4];
                    a[0]=i;
                    a[1]=j;
                    int x=i,y=j;
                    while(x<n && land[x][j]==1) x++;
                    while(y<m && land[i][y]==1) y++;
                    a[2]=x-1;
                    a[3]=y-1;
                    l.add(a);
                }
            }
        }
        int len=l.size();
        int[][]ans=new int[len][];
        for(int i=0;i<len;i++){
            ans[i]=l.get(i);
        }
        return ans;
    }
}