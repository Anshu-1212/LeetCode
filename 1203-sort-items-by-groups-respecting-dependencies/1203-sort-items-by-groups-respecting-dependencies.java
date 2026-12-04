class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        Map<Integer,List<Integer>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            if(group[i]==-1) group[i]=m++;
            if(!map.containsKey(group[i])) map.put(group[i],new ArrayList<>());
            map.get(group[i]).add(i);
        }
        int[]grin=new int[m];                       //group indegree
        int[]itin=new int[n];                       //item indegree
        List<Integer>[]gradj=new ArrayList[m];      //group adjacency     
        List<Integer>[]itadj=new ArrayList[n];      //item adjacency
        for(int i=0;i<m;i++){
            gradj[i]=new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            itadj[i]=new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            List<Integer>l=beforeItems.get(i);
            for(int a:l){
                if(group[i]!=group[a]){
                    gradj[group[a]].add(group[i]);
                    grin[group[i]]++;
                }
                else{
                    itadj[a].add(i);
                    itin[i]++;
                }
            }
        }
        Queue<Integer>qgr=new ArrayDeque<>();
        Queue<Integer>qit=new ArrayDeque<>();
        int[]ans=new int[n];
        int x=0;
        for(int i=0;i<m;i++){
            if(grin[i]==0) qgr.add(i);
        }
        while(!qgr.isEmpty()){
            int t=qgr.poll();
            for(int a:gradj[t]){
                grin[a]--;
                if(grin[a]==0) qgr.add(a);
            }
            if(map.get(t)==null)  continue;
            for(int b:map.get(t)){
                if(itin[b]==0) qit.add(b);
            }
            while(!qit.isEmpty()){
                int tt=qit.poll();
                ans[x++]=tt;
                for(int aa:itadj[tt]){
                    itin[aa]--;
                    if(itin[aa]==0) qit.add(aa);
                }
            }
        }
        return x==n?ans:new int[]{};
    }
}