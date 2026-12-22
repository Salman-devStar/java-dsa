public class incAndDec {
    public static void main(String[] args) {
        print(5);
    }
    public static void print(int x){
        if (x==1) {
            System.out.print(x+" ");
            return; // agar one sirf aik baar print karna ho
        }
       System.out.print(x+" ");
        print(x-1);
        System.out.print(x+" ");
    }
}
