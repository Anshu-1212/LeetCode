class Cashier {
    int c,N,dis;
    Map<Integer,Integer>map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map=new HashMap<>();
        c=0;
        N=n;
        dis=discount;
        int len=prices.length;
        for(int i=0;i<len;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double amt=0;
        int n=product.length;
        for(int i=0;i<n;i++){
            amt+=(amount[i]*map.get(product[i]));
        }
        if(c==N){
            c=0;
            amt=((100-dis)*amt)/100;
        }
        return amt;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */