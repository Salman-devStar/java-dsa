public class singleinPair{
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,3,3,4,5,5};
        int n = arr.length;

        // why it is not working <= ?
        // while(low<=high){
        //     int mid = low+(high-low)/2;
        //     if(mid%2 ==1)  mid--;

        //     if(arr[mid]==arr[mid+1]) low=mid+2;
        //     else high=mid;
        // }

       



        // code 
        int low = 0;
        int high = n-1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            // mid ko even banao
            if (mid % 2 == 1) {
                mid--;
            }

            if (arr[mid] == arr[mid + 1]) {

                // Pair correct hai
                // single right side mein hai
                low = mid + 2;

            } else {

                // Pair broken hai
                // single left side mein hai ya mid par hai
                high = mid;
            }
        }

        System.out.println(high);
        System.out.println(low);

    



        
    }
}