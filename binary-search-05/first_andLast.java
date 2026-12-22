import java.util.*;

public class first_andLast{
    public static void main(String[] args) {
        
        
    }

    ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        int n = arr.length;
        int low = 0;
        int high = n-1;
        int idx1 = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(x>arr[mid])  low = mid+1;
            else if(x<arr[mid]) high = mid-1;
            else {
                idx1 = mid;
                high = mid-1;
            }
        }
        // element not present 
        if(idx1 == -1){
            list.add(-1);
            list.add(-1);
            return list;
        }
        
        
        // last keliye
        low = 0;
        high = n-1;
        int idx2 = -1;
        
        while(low<=high){
            int mid = (low+high)/2;
            if(x>arr[mid])  low = mid+1;
            else if(x<arr[mid]) high = mid-1;
            else {
                idx2 = mid;
                low = mid+1;
            }
        }
        
        list.add(idx1);
        list.add(idx2);
        
        return list;
        
    }
}