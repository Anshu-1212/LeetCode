class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[]dpe=new int[n];
        int[]dps=new int[n];
        dpe[0]=1;
        dps[n-1]=1;
        int mx=-1;
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]) dpe[i]=1+dpe[i-1];
            else dpe[i]=1;
            mx=Math.max(mx,dpe[i]);
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]) dps[i]=1+dps[i+1];
            else dps[i]=1;
            mx=Math.max(mx,dps[i]);
        }
        for(int i=0;i<n;i++){
            int l=i>0?dpe[i-1]:0;
            int r=i+1<n?dps[i+1]:0;
            int v=Math.max(l+1,r+1);
            if(i>0 && i<n-1 && nums[i-1]<=nums[i+1]) v=Math.max(v,l+r+1);
            mx=Math.max(mx,v);
        }
        return mx;
    }
}