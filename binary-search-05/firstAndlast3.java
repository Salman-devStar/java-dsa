public class firstAndlast3 {
    public static void main(String[] args) {
        int x = 121;
        int result = x;
        int reverse = 0;
        while(x>0){
            reverse = reverse*10;
            reverse += x%10;
            // System.out.print(reverse+" ");
            x = x/10;
        }
        System.out.println(result+ "result");
        System.out.println(reverse+ "reverse");

        if(result==reverse){
            System.out.println(true);
        }else{
            System.out.println(false);
        }
        // return false;
    }
}
