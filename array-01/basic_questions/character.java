import java.util.Scanner;
public class character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter character: ");
        char ch = sc.next().charAt(0);
        int n = ch;
        if(n>=65 && n<=90) System.out.println("uppercase");
        if(n>=97 && n<=122) System.out.println("lowercase");

        if(n==97 || n== 101 || n == 105 || n==111 || n==117 || n== 65 || n==69 || n==73||n==79){
            System.out.println("vowel");
        }
        

// 73
// 79
// 85
        char first = 'A';
        char second = 'E';
        char third = 'I';
        char forth = 'O';
        char fifth = 'U';

        int n1 = first;
        int n2 = second;
        int n3 = third;
        int n4 = forth;
        int n5 = fifth;

        System.out.println(n1);
        System.out.println(n2);
        System.out.println(n3);
        System.out.println(n4);
        System.out.println(n5);
        // System.out.println(n);
        

        sc.close();
        
    }
}
