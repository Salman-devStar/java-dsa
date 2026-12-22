public class reverse {
    public static void main(String[] args) {
        int[] arr = {111, 222, 333, 444, 555};

        for (int i = 0; i < arr.length; i++) {
            int original = arr[i];
            int n = arr[i];
            int reverse = 0;
            while (n>0) {
                reverse *= 10;
                int lastDigit = n%10;
                reverse += lastDigit;
                n /= 10;
            }
            if(original!= reverse){
                // return false;
            }
        }

        // return  true;
    }
}
