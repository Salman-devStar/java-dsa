public class GlobalVar {
    // global variable 
    static int x = 10;
    public static void main(String[] args) {
        System.out.println(x);
        print();
        System.out.println(x);
    }

    public static void print() {
        x = 20;
        System.out.println(x);
    }
}
