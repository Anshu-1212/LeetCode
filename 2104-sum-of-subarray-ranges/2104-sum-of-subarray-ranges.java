class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int mx=Integer.MIN_VALUE;
            int mn=Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                mx=Math.max(mx,nums[j]);
                mn=Math.min(mn,nums[j]);
                ans+=(mx-mn);
            }
        }
        return ans;
    }
}