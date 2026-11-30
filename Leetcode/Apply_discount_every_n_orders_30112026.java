package Leetcode;

// leetcode - 1357
// tc - constructor - O(products) & getBill - O(products bought)
// sc - O(products)
class Cashier {
    int n;
    int curr = 0;
    int discount;
    HashMap<Integer, Integer> mp;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        mp = new HashMap<>();

        for(int i = 0; i < products.length; i++) {
            mp.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        curr++;
        double total = 0;

        for(int i = 0; i < product.length; i++) {
            total += mp.get(product[i]) * amount[i];
        }

        if(curr % n == 0) return (total * (100 - discount)) / 100;
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */