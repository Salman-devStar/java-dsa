package gfg;

public class CountWays{
    public static void main(String[] args) {
        
    }
    public int Stair(int n) {
        // code here
        if(n==1) return 1;
        if(n==2) return 2;
        return Stair(n-1) + Stair(n-2);
    }
}