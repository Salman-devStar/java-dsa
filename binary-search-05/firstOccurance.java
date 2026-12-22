public class firstOccurance {
    public static void main(String[] args) {
        int[] arr = {-20,1,5,5,5,25,35,36};
        int res = BinarySearch(arr,5);
        System.out.println(arr[res]+" "+res);
    }

    public static int BinarySearch(int[] arr, int target){
        int n= arr.length;
        int low = 0;
        int high = n-1;
        int idx = -1;
        while (low<=high) {
            int mid = (low+high)/2;
            if(target>arr[mid]) low = mid+1;
            else if(target<arr[mid]) high = mid-1;
            else {
                idx = mid;
                high = mid-1;
            }
        }
        return idx;
    }
}
