class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String>src=new HashSet<>();
        Set<String>dst=new HashSet<>();
        for(var l:paths){
            String u=l.get(0);
            String v=l.get(1);
            src.add(u);
            dst.add(v);
        }
        for(String a:dst){
            if(!src.contains(a)) return a;
        } 
        return "";
    }
}