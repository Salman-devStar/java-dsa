public class ArrangingCoin {
    public static void main(String[] args) {
        int result = Coins(8);
        // System.out.println(result);

        }
        public static int Coins(int n){

        int low = 0;
        int high = n;
        int ans = 0;
        while (low<=high) {
            int mid = low+(high-low)/2;

            int coins = mid*(mid+1)/2;
            if(coins == n) return mid;
            else if(coins < n) low = mid+1;
            else {
                ans = mid;
                high = mid-1;
            }
        }
        System.out.println(high);
        System.out.println(low);

        return high;
    }
}
