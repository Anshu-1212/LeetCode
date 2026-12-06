// class Solution {
//     Map<Integer,List<Integer>>map;
//     int N;
//     int[][]ans;
//     public int[][] validArrangement(int[][] pairs) {
//         Map<Integer,Integer>deg=new HashMap<>();
//         map=new HashMap<>();
//         N=pairs.length;
//         for(int[]p:pairs){
//             int st=p[0],end=p[1];
//             if(!map.containsKey(st)) map.put(st,new ArrayList<>());
//             map.get(st).add(end);
//             deg.put(st,deg.getOrDefault(st,0)+1);
//             deg.put(end,deg.getOrDefault(end,0)-1);
//         }
//         int stNode=pairs[0][0];
//         for(var e:deg.entrySet()){
//             if(e.getValue()==1) stNode=e.getKey();
//         }
//         ans=new int[N][2];
//         List<Integer>l=new ArrayList<>();
//         l.add(stNode);
//         dfs(stNode,l);
//         return ans;
//     }
//     public void dfs(int u,List<Integer>l){
//         if(l.size()==N+1){
//             for(int i=1;i<=N;i++){
//                 int x=l.get(i);
//                 int y=l.get(i-1);
//                 ans[i-1][0]=y;
//                 ans[i-1][1]=x;
//             }
//         }
//         List<Integer>out=map.get(u);
//         if(out==null) return;
//         int len=out.size();
//         for(int i=0;i<len;i++){
//             int v=out.remove(i);
//             l.add(v);
//             dfs(v,l);
//             l.remove(l.size()-1);
//             out.add(i,v);
//         }
//     }
// }
class Solution {
    Map<Integer,List<Integer>>map;
    int N;
    int[][]ans;
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Integer>deg=new HashMap<>();
        map=new HashMap<>();
        N=pairs.length;
        for(int[]p:pairs){
            int st=p[0],end=p[1];
            if(!map.containsKey(st)) map.put(st,new ArrayList<>());
            map.get(st).add(end);
            deg.put(st,deg.getOrDefault(st,0)+1);
            deg.put(end,deg.getOrDefault(end,0)-1);
        }
        int stNode=pairs[0][0];
        for(var e:deg.entrySet()){
            if(e.getValue()==1){
                stNode=e.getKey();
                break;
            } 
        }
        List<Integer>l=new ArrayList<>();
        dfs(stNode,l);
        ans=new int[N][2];
        Collections.reverse(l);
        for(int i = 1; i < l.size(); i++) {
            ans[i-1][0] = l.get(i-1);
            ans[i-1][1] = l.get(i);
        }
        return ans;
    }
    public void dfs(int u,List<Integer>l){
        List<Integer>out=map.get(u);
        while(out!=null && !out.isEmpty()) {
            int v = out.remove(out.size()-1);
            dfs(v,l);
        }
        l.add(u);
    }
}