class Solution {
    Map<Integer,int[]>map1;
    Map<Integer,int[]>map2;
    public boolean possiblyEquals(String s1, String s2) {
        map1=new HashMap<>();
        map2=new HashMap<>();
        char[]f1=convert(s1,map1);
        char[]f2=convert(s2,map2);
        int n=f1.length;
        int m=f2.length;
        int[][][]dp=new int[n+1][m+1][2000];
        for(var a:dp){
            for(var b:a) Arrays.fill(b,-1);
        }
        return solve(f1,f2,0,0,0,dp);
    }
    public boolean solve(char[]a,char[]b,int i,int j,int d,int[][][]dp){
        int n=a.length;
        int m=b.length;
        if(i==n && j==m) return d==0;
        if(dp[i][j][d+1000]!=-1) return dp[i][j][d+1000]==1;
        boolean ans=false;
        if(i==n){
            if(b[j]!='.'){
                if(d<=0) return false;
                ans|=solve(a,b,i,j+1,d-1,dp);
            } 
            else{
                for(int x:map2.get(j)) ans|=solve(a,b,i,j+1,d-x,dp);
            }
            dp[i][j][d+1000]=ans?1:0;
            return ans;
        }
        if(j==m){
            if(a[i]!='.'){
                if(d>=0) return false;
                ans|=solve(a,b,i+1,j,d+1,dp);
            }
            else{
                for(int x:map1.get(i)) ans|=solve(a,b,i+1,j,d+x,dp);
            }
            dp[i][j][d+1000]=ans?1:0;
            return ans;
        }
        if(i>=n || j>=m) return false;
        if(d>0){
            if(b[j]!='.') ans|=solve(a,b,i,j+1,d-1,dp);
            else{
                for(int x:map2.get(j)) ans|=solve(a,b,i,j+1,d-x,dp);
            }
        }
        else if(d<0){
            if(a[i]!='.') ans|=solve(a,b,i+1,j,d+1,dp);
            else{
                for(int x:map1.get(i)) ans|=solve(a,b,i+1,j,d+x,dp);
            }
        }
        else{
            if(a[i]=='.'){
                for(int x:map1.get(i)) ans|=solve(a,b,i+1,j,x,dp);
            }
            else if(b[j]=='.'){
                for(int x:map2.get(j)) ans|=solve(a,b,i,j+1,-x,dp);
            }
            else ans|=(a[i]==b[j] && solve(a,b,i+1,j+1,0,dp));
        }
        dp[i][j][d+1000]=ans?1:0;
        return ans;
    }
    public int[] get(int n){
        if(n<=9) return new int[]{n};
        if(n<=99) return new int[]{n,n%10+n/10};
        int c=n%10;
        n/=10;
        int b=n%10;
        n/=10;
        int a=n%10;
        return new int[]{a+b+c,a*10+b+c,a+b*10+c,a*100+b*10+c};
    }
    public char[] convert(String s,Map<Integer,int[]>map){
        List<Character>l=new ArrayList<>();
        int n=s.length(),i=0;
        while(i<n){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                l.add(ch);
                i++;
                continue;
            } 
            int num=0;
            char a=s.charAt(i);
            while(a>='1' && a<='9'){
                num=num*10+(a-'0');
                i++;
                if(i==n) break;
                a=s.charAt(i);
            }
            l.add('.');
            map.put(l.size()-1,get(num));
        }
        n=l.size();
        int k=0;
        char[]arr=new char[n];
        for(char f:l) arr[k++]=f;
        return arr;
    }
}