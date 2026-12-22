public class deleteElement {
    public static void main(String[] args) {
        int[] arr = {3,2,2,3};
        int res  = removeElement(arr,3);
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
    public static  int removeElement(int[] arr, int val) {
        int n = arr.length;
        int k = 0;
        for(int i=0; i<n; i++){
            if(arr[i] != val){
                arr[k] = arr[i];
                k++;
            }
        }
        return k;
    }
}
