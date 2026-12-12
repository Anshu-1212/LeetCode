class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++) nums[i]=Math.abs(nums[i]);
        Arrays.sort(nums);
        long ans=1;
        ans*=nums[n-1];
        ans*=nums[n-2];
        return ans*100000;
    }
}