public class RecUsingArray {
    public static void main(String[] args) {
        int[] arr = {1,2,34,50,100};

        // printArr(arr,0);
        // ArrReversePrint(arr,arr.length-1);

        // ArrReversePrintM2(arr,0);
       int ele = 50;
       boolean result =  exists(arr, ele , 0);
       System.out.println(result);
    }

    public static void printArr(int[] arr, int idx){
        if(idx == arr.length) return;
        
        System.out.print(arr[idx]+" ");
        printArr(arr,idx+1);

    }
    public static void ArrReversePrint(int[] arr, int idx){
        if(idx == -1) return;
        
        System.out.print(arr[idx]+" ");
        ArrReversePrint(arr,idx-1);

    }

    public static void ArrReversePrintM2(int[] arr, int idx){
        if(idx == arr.length) return;
        
        ArrReversePrintM2(arr,idx+1);
        System.out.print(arr[idx]+" ");

    }

    public static boolean exists(int[] arr, int target, int idx){
        if(idx == arr.length) {
            return false;
        }
        if(arr[idx] == target){
            return true;
        }
        return exists(arr, target, idx+1);


        
    }

    // home first occurance of element using recursion 
    // homework 2  reverse array using recursion
}

