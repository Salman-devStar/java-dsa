import java.util.Scanner;
public class minInArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the size of array: ");
        int n = sc.nextInt();
        

        int[] arr = new int[n]; 
       
        System.out.print("enter array elements : ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        // int max = arr[0];
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(max<arr[i]){
                max = arr[i];
            }

            if(min > arr[i]){
                min = arr[i];
            }
        }

        System.out.print("the max element in array is: "+max);
        System.out.print("the min value in array is: "+min);
        sc.close();
    }

   
}