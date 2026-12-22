public class kthSmallest {
    public static void main(String[] args) {
        int[] arr = {7, 10, 4,3 ,20, 15,3};
        int k = 3;
         for(int i=0; i<k; i++){
            int min = Integer.MAX_VALUE;
            int minIdx = -1;
            for(int j=i;j<arr.length;j++){
                if(arr[j]<min){
                    min = arr[j];
                    minIdx = j;
                }
            }
            
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
        
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
        System.out.println(k-1);
    }
}
