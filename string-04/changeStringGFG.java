public class changeStringGFG {
        public static void main(String[] args) {
            // pehla element deko agar lower hai to sare lower 

            // else sare upper karo
            String s = "pakistan";
            int first = s.charAt(0);

            if(first>65 && first<=90){
                System.out.println(s.toUpperCase());
            }else{
                System.out.println(s.toLowerCase());
            }
        }
}
