import java.util.ArrayList;

public class stringBuilder {
    public static void main(String[] args) {
        ArrayList<Character> str = new ArrayList<>();

        str.add('a');


        StringBuilder sb = new StringBuilder("Salman");
        System.out.println(sb+" : "+sb.capacity());
        sb.append("khan");
        sb.append("Chamba Gul ");
        sb.append("Chamba Gul 2");
        System.out.println(sb+" : "+sb.capacity());


        StringBuilder str2 = new StringBuilder(6);
        System.out.println(str2.capacity());
        str2.append("salmanBangash");
        System.out.println(str2.capacity());

        str2.setCharAt(0, 'P');
        System.out.println(str2);
        str2.reverse();
         
        System.out.println(str2);


        // reverse String 

        StringBuilder rev = new StringBuilder("Zeshaan");
        int i = 0;
        int j = rev.length()-1;
        while (i<j) {
            char temp1 = rev.charAt(i);
            char temp2 = rev.charAt(j);
            rev.setCharAt(i, temp2);
            rev.setCharAt(j, temp1);
            i++;j--;
        }

        System.out.println(rev);
    }
}
