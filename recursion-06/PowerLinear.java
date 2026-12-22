import java.util.Scanner;

public class PowerLinear{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter base: ");
        int a = sc.nextInt();
        System.out.print("enter power: ");
        int b = sc.nextInt();

        int res = Power(a, b);
        System.out.println(res);
    }

    public static int Power(int a, int b){
        if(b==0) return 1;
        return a*Power(a,b-1);
    }
}