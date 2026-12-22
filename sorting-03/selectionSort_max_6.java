public class selectionSort_max_6 {
    public static void main(String[] args) {
        int[] arr= {-2,8,7,3,8,9,10,17,12,19};
        int n = arr.length;

        for (int i = n-1; i>=0; i--) {
            int max = Integer.MIN_VALUE;
            int maxIdx = -1;
            for(int j=i; j>=0; j--){
                if(arr[j]>max){
                    max = arr[j];
                    maxIdx = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;
        }

        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }
}
