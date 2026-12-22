public class FindSingle {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,3,3,4,5,5};
        int n = arr.length;

        int low = 0;
        int high = n-1;
        while (low<high) {
            int mid = low+(high-low)/2;
            if(mid%2==1) mid--;

            if(arr[mid]==arr[mid+1]) low = mid+2;
            else high = mid;
            
        }

        System.out.println(high);
        System.out.println(low);
    }
}
