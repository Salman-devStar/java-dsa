public class powerOfTwo{
    public static void main(String[] args){

    }
    // public static boolean isPowerOfTwo(int n){
    //     if(n ==0 ) return false;
    //     while (n>1) {
    //         if(n%2 == 0) return false;
    //         n = n/2;
    //     };
    //     return true;
    // }
     public static boolean isPowerOfTwo(int n){
        return ((n&(n-1)) == 0);
    }
    // public static boolean isPowerOfTwo(int n){
    //     if(n ==0 ) return false;
    //     if(n == 1) return true;
    //     if(n%2 == 0) return false;
    //     return isPowerOfTwo(n/2);
    // }
}