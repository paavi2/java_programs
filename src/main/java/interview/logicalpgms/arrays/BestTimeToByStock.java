package interview.logicalpgms.arrays;

public class BestTimeToByStock {

    public static int maxProfitWithBruteForce(int[] prices) {
        int maxProfit = 0;
        for(int i=0; i<prices.length;i++){
            int currentProfit = 0;
            for(int j=i+1; j<prices.length; j++){
                currentProfit = prices[j] - prices[i];
                maxProfit = Math.max(currentProfit, maxProfit);
            }
        }
        return maxProfit;
    }

    public static int maxProfitWithTwoPointers(int[] prices){
        int maxProfit = 0;
        int buy = prices[0];
        for(int i=1; i<prices.length; i++){
            int sell = prices[i];
            if(buy > sell){
                buy = sell;
            }
            int currentProfit = sell - buy;
            maxProfit = Math.max(currentProfit,maxProfit);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfitWithTwoPointers(new int[]{7,6,4,3,1,8}));
    }
}
