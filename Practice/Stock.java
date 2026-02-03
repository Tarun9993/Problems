package COG_PRAC;

public class Stock {
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        int ans = maxProfit(arr);
        System.out.println(ans);
    }
    public static  int maxProfit(int[] prices) {
        int n = prices.length;
        int day = prices[0];
        int ans = 0;
        for(int i = 1; i<n; i++){
            if(day > prices[i]){
                day = prices[i];
            }
            int profit = prices[i] - day;
            ans = Math.max(profit,ans);
        }
        return ans;
    }
}
