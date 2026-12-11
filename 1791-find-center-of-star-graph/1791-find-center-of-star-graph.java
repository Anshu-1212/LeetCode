class Solution {
    public int findCenter(int[][] edges) {
        Set<Integer>set=new HashSet<>();
        for(int[]e:edges){
            int u=e[0],v=e[1];
            if(set.contains(u)) return u;
            if(set.contains(v)) return v;
            set.add(u);
            set.add(v);
        }
        return -1;
    }
}