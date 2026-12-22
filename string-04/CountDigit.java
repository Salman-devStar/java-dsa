import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number: ");
        int n = sc.nextInt();

        String s = ""+n;

        System.out.println(s.length());
        sc.close();


        String str = "Salman";
        char[] arr = str.toCharArray();
        for (char c : arr) {
            System.out.print(c+" ");
        }
    }
}
