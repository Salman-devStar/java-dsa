public class peakAtMountain4{
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6,5,4,3,2,1};
        int res = peakIndexInMountainArray(arr);
        System.out.println(arr[res]);

    }

    public static int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int low = 0; 
        int high = n-1;
        while(low<high){
            int mid = (low+high)/2;
            if (arr[mid] > arr[mid + 1]) {
                high = mid; 
            }
            else {
                low = mid+1;
            }
           
        }
        return low;
    }
}