public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] price) {
        if (price == null) {
            throw new IllegalArgumentException("price must not be null");
        }

        int minprice = Integer.MAX_VALUE;
        int maxprofit = 0;
        for(int i=0;i<price.length;i++){
            minprice = Math.min(minprice,price[i]);
            maxprofit = Math.max(maxprofit,price[i]-minprice);
        }
        return maxprofit;
    }
}
