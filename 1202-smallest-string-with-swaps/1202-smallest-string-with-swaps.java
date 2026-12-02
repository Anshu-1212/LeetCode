class Solution {
    int[]par;
    int[]size;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        par=new int[n];
        size=new int[n];
        for(int i=0;i<n;i++){
            par[i]=i;
            size[i]=1;
        }
        for(var p:pairs){
            union(p.get(0),p.get(1));
        }
        Map<Integer,List<Character>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int p=find(i);
            if(!map.containsKey(p)){
                map.put(p,new ArrayList<>());
            }
            map.get(p).add(ch);
        }
        for(var v:map.values()){
            Collections.sort(v,Collections.reverseOrder());
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            int p=find(i);
            List<Character>l=map.get(p);
            ans.append(l.remove(l.size()-1));
        }
        return ans.toString();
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
            }
            else{
                par[la]=lb;
                size[lb]+=size[la];
            }
        }
    }
}