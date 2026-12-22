public class preInPost {
    public static void main(String[] args) {
        pip(2);

    }

    public  static  void pip(int n){
        if(n==0) return;
        System.out.print("pre "+n+" ");
        pip(n-1);
        System.out.print("ٰIn"+n+" ");
        pip(n-1);
        System.out.print("post "+n+" ");
    }
}
