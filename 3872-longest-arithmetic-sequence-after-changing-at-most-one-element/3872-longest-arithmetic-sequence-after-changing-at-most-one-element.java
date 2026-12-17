class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int[]pref=new int[n];
        int[]suff=new int[n];
        pref[0]=1;
        pref[1]=2;
        suff[n-1]=1;
        suff[n-2]=2;
        int mx=-1;
        for(int i=2;i<n;i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]) pref[i]=1+pref[i-1];
            else pref[i]=2;
            mx=Math.max(mx,pref[i]);
        }
        for(int i=n-3;i>=0;i--){
            if(nums[i]-nums[i+1]==nums[i+1]-nums[i+2]) suff[i]=1+suff[i+1];
            else suff[i]=2;
            mx=Math.max(mx,suff[i]);
        }
        for(int i=0;i<n;i++){
            int l=i-1>=0?pref[i-1]:0;
            int r=i+1<n?suff[i+1]:0;
            mx=Math.max(mx,Math.max(l+1,r+1));
            // int dl,dr,dc;
            // boolean fl=false,fr=false,fc=false;
            if(i-2>=0 && i+1<n && 2*(nums[i-1]-nums[i-2])==nums[i+1]-nums[i-1]){
                mx=Math.max(mx,l+2);
            }
            if(i-1>=0 && i+2<n && 2*(nums[i+2]-nums[i+1])==nums[i+1]-nums[i-1]){
                mx=Math.max(mx,r+2);
            }
            if(i-2>=0 && i+2<n && nums[i+2]-nums[i+1]==nums[i-1]-nums[i-2] && 2*(nums[i+2]-nums[i+1])==nums[i+1]-nums[i-1]){
                mx=Math.max(mx,l+r+1);
            }
        }
        return mx;
    }
}