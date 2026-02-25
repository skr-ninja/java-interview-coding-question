package datastructure.array;

public class BestTimeBuyAndSellStock {

    public static void main(String[] args) {
        int [] arr = {7,1,5,3,6,4};

        int maxProfit = maxProfit(arr);
        System.out.println(maxProfit);
    }

    public static int maxProfit(int[] prices) {
         int minPrice = Integer.MAX_VALUE;
         int maxProfit = 0;
         for (int price : prices) {
             if (price < minPrice) {
                 minPrice = price;
             }
             else {
                 maxProfit = Math.max(maxProfit, price - minPrice);
             }
         }
         return maxProfit;
    }
}
