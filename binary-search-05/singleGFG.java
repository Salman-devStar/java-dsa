public class singleGFG {

     int single(int[] arr) {
        int n=arr.length;
        
        if(arr.length == 1) return arr[0];
        if(arr[0] != arr[1]) return arr[0];
        if(arr[n-1] != arr[n-2]) return arr[n-1];
        
        
        int low = 0, high = n-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            
            if(arr[mid]!=arr[mid-1] && arr[mid]!=arr[mid+1]){
                return arr[mid];
            }
            
            int fir = mid, sec =mid;
            if(arr[mid] == arr[mid-1]) fir = mid-1;
            else sec = mid+1;
            
            int letfCount = fir-low;
            int rightCount = high-sec;
            
            if(letfCount%2 == 0) low = sec+1;
            else high = fir-1;
            
        }
        // randome return
        return 345;
        
    }
}