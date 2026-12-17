import java.util.*;

class Solution {
    public int maxProfit(int[] prices) {
        int buyP=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<prices.length;i++){
            if(buyP<prices[i]){
               int profit=prices[i]-buyP;
                maxProfit=Math.max(profit,maxProfit);
            }else{
                buyP=prices[i];
            }
        }  
        return maxProfit;  
    }
}