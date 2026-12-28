class Solution {
    public int minLights(int[] l) {
        int n=l.length;
        int[]a=new int[n];
        boolean[]ill=new boolean[n];
        for(int i=0;i<n;i++){
            if(l[i]>0){
                a[Math.max(0,i-l[i])]++;
                if(i+l[i]+1<n) a[i+l[i]+1]--;
            }
        }
        for(int i=1;i<n;i++) a[i]+=a[i-1];
        for(int i=0;i<n;i++){
            if(a[i]>0) ill[i]=true;
        }
        int ans=0;
        for(int i=0;i<n;){
            if(ill[i]){
                i++;
                continue;
            }
            // if(!ill[i] && (i+1<n || ill[i+1])){
            if(i+1>=n || ill[i+1]){
                ans++;
                // ill[i]=true;
                // if(i+1<n) ill[i+1]=true;
                // if(i-1>=0) ill[i-1]=true;
                i+=2;
                continue;
            }
            if(i+1<n && !ill[i+1]){
                ans++;
                i+=3;
                continue;
            }
        }
        return ans;
    }
}