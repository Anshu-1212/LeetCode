// class Solution {
//     int[]par;
//     int[]size;
//     public boolean[] friendRequests(int n, int[][] res, int[][] req) {
//         int len=req.length;
//         boolean[]ans=new boolean[len];
//         par=new int[n];
//         size=new int[n];
//         for(int i=0;i<n;i++){
//             par[i]=i;
//             size[i]=1;
//         }
//         for(int i=0;i<len;i++){
//             int u=req[i][0];
//             int v=req[i][1];
//             int lu=find(u);
//             int lv=find(v);
//             if(lu==lv){
//                 ans[i]=true;
//                 continue;
//             } 
//             boolean f=false;
//             for(int[]r:res){
//                 int x=r[0],y=r[1];
//                 int lx=find(x),ly=find(y);
//                 if((lu==lx && lv==ly) || (lu==ly && lv==lx)){
//                     f=true;
//                     break;
//                 }
//             }
//             if(f) ans[i]=false;
//             else{
//                 union(u,v);
//                 ans[i]=true;
//             }
//         }
//         return ans;
//     }
//     public int find(int a){
//         if(par[a]==a) return a;
//         return par[a]=find(par[a]);
//     }
//     public void union(int a,int b){
//         int la=find(a);
//         int lb=find(b);
//         if(la!=lb){
//             if(size[la]>size[lb]){
//                 par[lb]=la;
//                 size[la]+=size[lb];
//             }
//             else{
//                 par[la]=lb;
//                 size[lb]+=size[la];
//             }
//         }
//     }
// }
// class Solution {
//     int[]par;
//     int[]size;
//     Set<Integer>[]ban;
//     public boolean[] friendRequests(int n, int[][] res, int[][] req) {
//         int len=req.length;
//         boolean[]ans=new boolean[len];
//         par=new int[n];
//         size=new int[n];
//         ban=new HashSet[n];
//         for(int i=0;i<n;i++){
//             par[i]=i;
//             size[i]=1;
//             ban[i]=new HashSet<>();
//         }
//         for(int[]r:res){
//             ban[r[0]].add(r[1]);
//             ban[r[1]].add(r[0]);
//         }
//         for(int i=0;i<len;i++){
//             int u=req[i][0];
//             int v=req[i][1];
//             int lu=find(u);
//             int lv=find(v);
//             if(lu==lv){
//                 ans[i]=true;
//                 continue;
//             } 
//             boolean f=false;
//             for(int a:ban[lu]){
//                 int la=find(a);
//                 if(la==lv){
//                     f=true;
//                     break;
//                 }
//             }
//             if(f) continue;
//             for(int a:ban[lv]){
//                 int la=find(a);
//                 if(la==lu){
//                     f=true;
//                     break;
//                 }
//             }
//             if(!f){
//                 union(u,v);
//                 ans[i]=true;
//             }
//         }
//         return ans;
//     }
//     public int find(int a){
//         if(par[a]==a) return a;
//         return par[a]=find(par[a]);
//     }
//     public void union(int a,int b){
//         int la=find(a);
//         int lb=find(b);
//         if(la!=lb){
//             if(size[la]>size[lb]){
//                 par[lb]=la;
//                 size[la]+=size[lb];
//                 for(int x:ban[lb]){
//                     ban[la].add(x);
//                 }
//             }
//             else{
//                 par[la]=lb;
//                 size[lb]+=size[la];
//                 for(int x:ban[la]){
//                     ban[lb].add(x);
//                 }
//             }
//         }
//     }
class Solution {
    int[]par;
    int[]size;
    Set<Integer>[]ban;
    public boolean[] friendRequests(int n, int[][] res, int[][] req) {
        int len=req.length;
        boolean[]ans=new boolean[len];
        par=new int[n];
        size=new int[n];
        ban=new HashSet[n];
        for(int i=0;i<n;i++){
            par[i]=i;
            size[i]=1;
            ban[i]=new HashSet<>();
        }
        for(int[]r:res){
            ban[r[0]].add(r[1]);
            ban[r[1]].add(r[0]);
        }
        for(int i=0;i<len;i++){
            int u=req[i][0];
            int v=req[i][1];
            int lu=find(u);
            int lv=find(v);
            if(lu==lv){
                ans[i]=true;
                continue;
            }
            if(ban[lu].contains(lv)) continue;
            if(ban[lv].contains(lu)) continue;
            union(u,v);
            ans[i]=true;
        }
        return ans;
    }
    public int find(int a){
        if(par[a]==a) return a;
        return par[a]=find(par[a]);
    }
    public void union(int a,int b){
        int la=find(a);
        int lb=find(b);
        if(la!=lb){
            if(size[la]>size[lb]){
                par[lb]=la;
                size[la]+=size[lb];
                for(int x:ban[lb]){
                    ban[la].add(find(x));
                }
            }
            else{
                par[la]=lb;
                size[lb]+=size[la];
                for(int x:ban[la]){
                    ban[lb].add(find(x));
                }
            }
        }
    }
}