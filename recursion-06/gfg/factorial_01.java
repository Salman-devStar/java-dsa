package gfg;

public class factorial_01 {
    public static void main(String[] args) {
        int res = fact2(5);
        System.out.println(res);
    }
    public static int fact(int n){
        if(n==0 || n==1) return 1;
        int ans =  n*fact(n-1);
        return ans;
    }
    public static int fact2(int n){
        return n<=1 ? 1: n*fact2(n-1);
    }


}
