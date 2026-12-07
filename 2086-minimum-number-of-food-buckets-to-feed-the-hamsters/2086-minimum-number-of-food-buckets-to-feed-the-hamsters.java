class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        char[]arr=hamsters.toCharArray();
        for(int i=0;i<n;i++){
            if(arr[i]=='H'){
                // if((i-1>=0 && arr[i-1]=='.') || (i+1<n && arr[i+1]=='.'))
                if((i-1<0 || arr[i-1]=='H') && (i+1>=n || arr[i+1]=='H')) return -1;
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(arr[i]=='B' || arr[i]=='.') continue;
            if(i-1>=0 && arr[i-1]=='B') continue;
            if(i+1<n && arr[i+1]=='.'){
                ans++;
                arr[i+1]='B';
                continue;
            }
            ans++;
        }
        return ans;
    }
}