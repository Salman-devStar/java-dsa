public class bubbleSort_2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        // int[] arr = {1,3,4,-5,9,-77,8,2,1};
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            int swaps = 0;
            for(int j=0; j<n-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaps++;
                }
            }
            System.out.print("swap: "+swaps);
            if(swaps == 0) break;
        }
       
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }
}
