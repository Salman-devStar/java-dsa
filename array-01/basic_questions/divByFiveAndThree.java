import java.util.Scanner;

public class divByFiveAndThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a number: ");
        int a = sc.nextInt();
        

        if(a%5==0 && a%11==0 ){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
            
        
        sc.close();
    }
}
