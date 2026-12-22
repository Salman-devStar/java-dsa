public class XorLeftToRight {
    public static void main(String[] args) {
        
    }
    public static  int xor(int n){
        if(n%4 == 1) return 1;
        else if(n%4 == 2) return n+1;
        else if(n%4 == 3) return 0;
        else return 0;
    }
    public static  int findXOR(int l, int r){
        return xor(l-1)^xor(r);
    }
}
