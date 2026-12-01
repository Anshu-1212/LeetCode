class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int st=1,end=2*(int)1e9;
        int ans=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int x=fn(mid,a,b,c);
            if(x>=n){
                ans=mid;
                end=mid-1;
            } 
            else st=mid+1;
        }
        return ans;
    }
    public long lcm(long a,long b){
        long x=a*b;
        while(b%a!=0){
            long temp=a;
            a=b%a;
            b=temp;
        }
        return x/a;
    }
    public int fn(int x,int a,int b,int c){
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ca=lcm(c,a);
        long abc=lcm(ab,c);
        int na=x/a;
        int nb=x/b;
        int nc=x/c;
        int naib=(int)(x/ab);
        int nbic=(int)(x/bc);
        int ncia=(int)(x/ca);
        int naibic=(int)(x/abc);
        return na+nb+nc-naib-nbic-ncia+naibic;
    }
}