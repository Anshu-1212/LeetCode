class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        List<String>l=new ArrayList<>();
        int nsub=sub.length(),ns=s.length();
        for(int i=0;i+nsub<=ns;i++){
            l.add(s.substring(i,i+nsub));
        }
        Map<Character,Set<Character>>map=new HashMap<>();
        for(char[]m:mappings){
            char ch1=m[0],ch2=m[1];
            if(!map.containsKey(ch1)) map.put(ch1,new HashSet<>());
            map.get(ch1).add(ch2);
        }
        outer:for(String a:l){
            inner:for(int i=0;i<nsub;i++){
                if(sub.charAt(i)==a.charAt(i)) continue inner;
                if(!map.containsKey(sub.charAt(i))) continue outer;
                if(!map.get(sub.charAt(i)).contains(a.charAt(i))) continue outer;
            }
            return true;
        }
        return false;
    }
}