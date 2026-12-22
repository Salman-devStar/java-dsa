public class HCF {
    public static void main(String[] args) {


       
    }
    // public static int gcd(int a, int b) {
    //     int hcf = 1;
    //     for(int i=2; i<=Math.min(a,b); i++){
    //         if(a%i==0 && b%i==0) hcf = i;
    //     }
        
    //     return hcf;
    // }

    public static int gcd(int a, int b) {
        return helper(Math.min(a,b), Math.max(a,b));
    }
    public static int helper(int a , int b){
        if(a==0) return b;
        return helper(b%a,a);
    }
}
