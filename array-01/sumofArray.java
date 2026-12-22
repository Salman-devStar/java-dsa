import java.util.Scanner;

public class sumofArray{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("enter array elements : ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }

        System.out.print("the sum of array is: "+sum);

        sc.close();
    }
}