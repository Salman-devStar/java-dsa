import java.util.Scanner;

public class maxInTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first number: ");
        int a = sc.nextInt();
        System.out.println("enter second number: ");
        int b = sc.nextInt();

        if(a>b){
            System.out.println("first is greater");
        }
        else{
            System.out.println("second is greater");
        }
        sc.close();
    }
}
