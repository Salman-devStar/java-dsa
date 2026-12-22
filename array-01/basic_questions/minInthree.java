import java.util.Scanner;

public class minInthree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a number: ");
        int a = sc.nextInt();
        System.out.println("enter b number: ");
        int b = sc.nextInt();
        System.out.println("enter c number: ");
        int c = sc.nextInt();

        if(a<b){
            if (a<c) {
                System.out.println("a is smallest"); 
            }
            else{
                System.out.println("c is smallest");
            }
        }
        else{
            if(b<c){
                System.out.println("b is smallest");
            }
            else{
                System.out.println("c is smallest");
            }
           
        }
        sc.close();
    }
}
