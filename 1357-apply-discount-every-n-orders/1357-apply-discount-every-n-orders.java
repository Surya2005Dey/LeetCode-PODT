class Cashier {
    int n;
    int discount;
     Map<Integer, Integer> mp = new HashMap<>();
    int cusNum;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill=0;
        cusNum+=1;
        for(int i=0;i<product.length;i++){
            bill+=amount[i]*mp.get(product[i]);
        }
        if(cusNum==n){
         cusNum=0;
         bill= bill*((100 - discount) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */