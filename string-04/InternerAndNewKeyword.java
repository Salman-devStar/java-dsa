public class InternerAndNewKeyword {
    public static void main(String[] args) {
        // String s = "salman";
        // // s.charAt(0) = 'k'; not possible

        // s = "khan";// new string bane memory mai
        // System.out.println(s);


        // String str = "Guddu";
        // String str2 = "Guddu";
        // // str1 and str2 pointing ot the same point there one memeory;
        // System.out.println(str);
        // System.out.println(str2);
        // String a= new String("Guddu");
        // System.out.println(a);


        // // how to change in string
        // String ch = "Salman";
        // System.out.println();
        // String NewCh = ch.substring(0,4)+'o'+ch.substring(5);
        // System.out.println(NewCh);


        String one = new String("salman");
        String two = new String("salman");
        System.out.println(one.equals(two));// true
        System.out.println(one == two);//false
    }
}
