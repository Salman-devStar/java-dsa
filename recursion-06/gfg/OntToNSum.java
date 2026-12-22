package gfg;

public class OntToNSum {
    public  static  int Sum(int n){
        return n+Sum(n-1);
    }
}
