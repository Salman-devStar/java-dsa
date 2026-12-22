public class selectionSort_5{
    public static void main(String[] args){
        int[] arr= {-2,8,7,3,8,9,10,17,12,19};
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            int min = Integer.MAX_VALUE;
            int minIdx = -1;
            for(int j=i; j<n; j++){
                if(arr[j]<min){
                    min = arr[j];
                    minIdx = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }

        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }
}