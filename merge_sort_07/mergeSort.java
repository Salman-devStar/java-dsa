public class mergeSort{
    public static void main(String[] args){
        int[] arr= {5,2,3,4,1,6,7,3};
        mergeSort1(arr);
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }

    public static void  mergeSort1(int[] arr){
        // step 1  create 2 new empty arrays 
        int n= arr.length;
        if(n==1) return ;
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];


        // step 2 copy past arr int into a and b
        int idx = 0; // idx big array pe travel karega

        for(int i=0; i<a.length; i++){
            a[i] = arr[idx++];
        }
        for(int i=0; i<b.length; i++){
            b[i] = arr[idx++];
        }

        // step 3 apply magic on a and b;
        mergeSort1(a);
        mergeSort1(b);

        // step 4 merge a and b into arr
        merge(a, b, arr);

    }

    public static  void merge(int[] a, int[] b, int[] c){
        int i=0,j=0,k=0;
        while (i<a.length && j<b.length) {
            if(a[i] < b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }

        while (i<a.length) {
            c[k++] = a[i++];
        }
        while (j<b.length) {
            c[k++] = b[j++];
        }
    }
}