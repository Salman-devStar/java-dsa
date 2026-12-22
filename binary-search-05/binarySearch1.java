public class binarySearch1{
    public static void main(String[] args) {
        int[] arr = {-20,1,5,8,25,35};
        int res = BinarySearch(arr,35);
        System.out.println(arr[res]+" "+res);
       
    }

    public static int BinarySearch(int[] arr, int target){
        int n = arr.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            // low + (high - low) / 2 standard formula
            if(target>arr[mid]) low = mid+1;
            else if(target<arr[mid]) high = mid-1;
            else return mid;
        }
        return -1;
    }
}