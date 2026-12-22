public class basicsOfRec{
    public static void main(String[] args) {
        // int res = Factorial(5);
        // System.out.println(res);

        print(10);
    }

    public static int Factorial(int n){
        if(n==1) return 1;
        return n*Factorial(n-1); 
    }

    public static void print(int n){
        if(n==0) return;
        System.out.print(n+" ");
        print(n-1);
    }
}