public class moveZeroToEnd_4 {
    public static void main(String[] args) {
        int[] arr= {0,1,-2,0,3,0,49,11,0};
        int n = arr.length;
        int j=0;
        for(int i=0; i<n; i++){
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

        for (int  ele : arr) {
            System.out.print(ele+" ");
        }
    }
}
