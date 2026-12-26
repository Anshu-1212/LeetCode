class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>ans=new ArrayList<>();
        boolean[]f=new boolean[101];
        for(int b:bulbs) f[b]=!f[b];
        for(int i=1;i<101;i++){
            if(f[i]) ans.add(i);
        }
        return ans;
    }
}