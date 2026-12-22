import java.util.Scanner;

public class printOneToN {
    static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number: ");
        n  =  sc.nextInt();
        printToN(1);

        sc.close();
    }

    public static void printToN(int x){
        if(x==0) return;
        printToN(x-1);
        System.out.print(x+" ");
     }

    // public static void printToN(int x, int n){
    //     if(x>n) return;
    //     System.out.print(x+" ");
    //     printToN(x+1,n);
    // }

    // public static void printToN(int x){
    //     if(x>n) return;
    //     System.out.print(x+" ");
    //     printToN(x+1);
    // }
}
