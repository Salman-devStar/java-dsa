public class rotateArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int n = arr.length;
        print(arr);
        int d = 2;
        reverse(arr, 0, d-1);
        System.out.println("first part rotation");
        print(arr);
        reverse(arr, d, n-1);
        System.out.println("second part rotation");
        print(arr);

        reverse(arr, 0, n-1);
        System.out.println("final part rotation");
        print(arr);


    }
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+ " ");
        }
        System.out.println();
    }

    public static void reverse(int[] brr,int i,int j){
        
        while(i<j){
            int temp = brr[i];
            brr[i] = brr[j];
            brr[j] = temp;
            i++;
            j--;
        }
    }
}
