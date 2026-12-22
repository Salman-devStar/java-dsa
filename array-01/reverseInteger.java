public class reverseInteger{
    public static void main(String[] args){
        int n= 1534236469;
        if(n<0) n = -1*n;

        int reverse = 0;
        while (n>0) {
            reverse = reverse*10;
            reverse += n%10;
            n = n/10;            
        }

        System.out.println(reverse);
    }
    
}