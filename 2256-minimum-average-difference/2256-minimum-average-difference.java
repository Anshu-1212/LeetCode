class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[]pref=new long[n];
        long[]suff=new long[n];
        pref[0]=nums[0];
        suff[n-1]=nums[n-1];
        for(int i=1;i<n;i++){
            pref[i]+=(pref[i-1]+nums[i]);
        }
        for(int i=n-2;i>=0;i--){
            suff[i]+=(suff[i+1]+nums[i]);
        }
        int ans=Integer.MAX_VALUE,idx=-1;
        for(int i=0;i<n-1;i++){
            int val=(int)Math.abs((pref[i]/(i+1))-(suff[i+1]/(n-i-1)));
            if(ans>val){
                idx=i;
                ans=val;
            }
        }
        if((pref[n-1]/n)<ans) return n-1;
        return idx;
    }
}