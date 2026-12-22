public class counts {
   public static void main(String[] args) {
        String s = "the quik brown fox jumps over the lazy dog.";

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == 'a'|| ch == 'e'||ch == 'i'||ch == 'o'|| ch == 'u'){
                count++;
            }

            
        }

        System.out.println(count);
   } 
}
