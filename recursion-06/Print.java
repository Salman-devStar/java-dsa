import java.util.Scanner;

public class Print{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // OneToN(n);
        // DecInc(n);
        // int res = fact2(n);
        // System.out.println(res);
    //    int res =  LinearPow2(2,4);
    reverse(12345, 0);
    //    System.out.println(res);
        // sc.close();
    }
    // print 1 to 10 
    // public static void OneToN(int n) {
    //     if(n==0) return;
    //     OneToN(n-1);
    //     System.out.println(n);
    // }
    // public static void OneToN(int n, int x) {
    //     if(n>x) return;
    //     System.out.println(n);
    //     OneToN(n+1, x);
    // }

    public static void DecInc(int n){
        if(n==0) return;
        // if(n==1){ method 1
        //     System.out.println(n);
        //     return;
        // }
        System.out.println(n);
        DecInc(n-1);
        if(n!=1) System.out.println(n);

    }
    public static int fact(int n){
        if(n==0 || n==1) return 1;
        return n*fact(n-1);
    }
    // using ternary operator
    public static int fact2(int n){
        return n<=1 ? 1: n*fact2(n-1);
    }

    public static int LinearPow(int a, int b){
        if(b==0) return 1;
        return a*LinearPow(a, b-1);
    }

    //log  time complexity
    // public static int LinearPow2(int a, int b){
    //     if(b==0) return 1;
    //     int call = LinearPow(a, b/2);
    //     if(b%2==0){
    //         return  call*call;
    //     }else{
    //         return a*call*call;
    //     }
    // }

    public static int reverse(int n, int r){
        if(n==0){
            return r;
        }
        return reverse(n/10, r*10+n%10);
    }
}