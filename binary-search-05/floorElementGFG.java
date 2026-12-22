public class floorElementGFG {
    public static void main(String[] args) {
    
    }
    static int findFloor(int[] arr, int x) {
        int n = arr.length;
        int low = 0;
        int high = n-1;
        int idx = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]<=x) {
                idx = mid;
                low = mid+1;
            }
            else {
                high = mid-1;
            }
        }
        
        return idx;
        
    }
}