public class Q3 {
    public static void main(String[] args) {
        int[] stocks = {7,6,4,3,1};
        int buy = stocks[0] , profit = Integer.MIN_VALUE;

        for(int i = 1 ; i < stocks.length ; i++){
            if(buy > stocks[i])
                buy = stocks[i];

            if(stocks[i] - buy > profit){
                profit = stocks[i] - buy;
            }
        }

        System.out.println(profit);
    }
}
