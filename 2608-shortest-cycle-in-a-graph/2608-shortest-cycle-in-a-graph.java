// class Solution {
//     public int findShortestCycle(int n, int[][] edges) {
//         List<List<Integer>>adj=new ArrayList<>();
//         for(int i=0;i<n;i++) adj.add(new ArrayList<>());
//         for(int[]e :edges){
//             adj.get(e[0]).add(e[1]);
//             adj.get(e[1]).add(e[0]);
//         }
//         int[]par=new int[n];
//         Queue<int[]>q=new ArrayDeque<>();
//         int ans=-1;
//         for(int i=0;i<n;i++){
//             if(par[i]!=-1) continue;
//             q.add(new int[]{i,0});
//             while(!q.isEmpty()){
//                 int[]t=q.poll();
//                 int node=t[0];
//                 int lvl=t[1];
//                 for(int nb:adj.get(node)){
//                     if(par[node]==nb) continue;
//                     if(par[nb]==-1){
//                         q.add(new int[]{nb,lv+1});
//                         par[nb]=node;
//                     }
//                     else{
//                         ans=Math.min(ans,)
//                     }
//                 }
//             }
//         }
//     }
// }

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
            // if(par[i]!=-1) continue;
        int[]par=new int[n];
        Arrays.fill(par,-1);
        int[]dist=new int[n];
            q.add(i);
            dist[i]=0;
            while(!q.isEmpty()){
                // int[]t=q.poll();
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

// class Solution {
//     public int findShortestCycle(int n, int[][] edges) {
//         List<List<Integer>>adj=new ArrayList<>();
//         for(int i=0;i<n;i++) adj.add(new ArrayList<>());
//         for(int[]e :edges){
//             adj.get(e[0]).add(e[1]);
//             adj.get(e[1]).add(e[0]);
//         }
//         boolean[]vis=new boolean[n];
//         Queue<Integer>q=new ArrayDeque<>();
//             int[]par=new int[n];
//             int[]dist=new int[n];
//         int ans=Integer.MAX_VALUE;
//         for(int i=0;i<n;i++){
//             // if(vis[i]) continue;
//             q.add(i);
//             // vis[i]=true;
//             dist[i]=0;
//             x:while(!q.isEmpty()){
//                 // int[]t=q.poll();
//                 int node=q.poll();
//                 int lvl=dist[node];
//                 for(int nb:adj.get(node)){
//                     if(par[node]==nb) continue;
//                     if(par[nb]==-1){
//                         q.add(nb);
//                         par[nb]=node;
//                         dist[nb]=lvl+1;
//                     }
//                     else{
//                         ans=Math.min(ans,dist[node]+dist[nb]+1);
//                         break x;
//                     }
//                 }
//             }
//         }
//         return ans==Integer.MAX_VALUE?-1:ans;
//     }
// }