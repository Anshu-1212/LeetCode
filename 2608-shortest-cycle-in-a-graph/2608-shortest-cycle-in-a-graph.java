class Solution {
    public int findShortestCycle(int n, int[][] edges) {
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int[]e :edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Queue<Integer>q=new ArrayDeque<>();
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int[]par=new int[n];
            Arrays.fill(par,-1);
            int[]dist=new int[n];
            q.add(i);
            dist[i]=0;
            while(!q.isEmpty()){
                int node=q.poll();
                int lvl=dist[node];
                for(int nb:adj.get(node)){
                    if(par[node]==nb) continue;
                    if(par[nb]==-1){
                        q.add(nb);
                        par[nb]=node;
                        dist[nb]=lvl+1;
                    }
                    else{
                        ans=Math.min(ans,dist[node]+dist[nb]+1);
                    }
                }
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}

//wrong approach
// class Solution {
//     int ans;
//     public void dfs(int node,int par,int[]vis,int lv,List<List<Integer>>adj){
//         // System.out.print("  "+node+" "+lv+" "+vis[node]);
//         if(vis[node]<=lv){
//             ans=Math.min(ans,lv-vis[node]);
//             // System.out.print(" ans : "+ans);
//             return;
//         } 
//         else vis[node]=lv;
//         for(int nb:adj.get(node)){
//             if(nb==par) continue;
//             dfs(nb,node,vis,lv+1,adj);
//         }
//     }
//     public int findShortestCycle(int n, int[][] edges) {
//         List<List<Integer>>adj=new ArrayList<>();
//         for(int i=0;i<n;i++) adj.add(new ArrayList<>());
//         for(int[]e :edges){
//             adj.get(e[0]).add(e[1]);
//             adj.get(e[1]).add(e[0]);
//         }
//         ans=Integer.MAX_VALUE;
//         int[]vis=new int[n];
//         Arrays.fill(vis,Integer.MAX_VALUE);
//         for(int i=0;i<n;i++){
//             if(vis[i]!=Integer.MAX_VALUE) continue;
//             dfs(i,-1,vis,0,adj);
//         }
//         return ans==Integer.MAX_VALUE?-1:ans;
//     }
// }
