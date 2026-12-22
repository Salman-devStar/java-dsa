import java.util.Scanner;

public class basic{
    public static void main(String[] args){
        // char[] ch = {'s','a','l','m','a','n'};

        // for (char c : ch) {
        //     System.out.println(c+" ");
        // }


        // String str = "this is great";
        // System.out.println(str);

        Scanner sc = new Scanner(System.in);
        // String str = sc.next();
        // System.out.println(str);


        // this is for sentence input
        // String line = sc.nextLine();
        // System.out.println(line);

        // charAt() , length();

        String s = "salman";
        // accessing element using index
        // System.out.println(s.charAt(4));

        // for print lenght
        // System.out.println(s.length());

        // spaces also counts
 
        // it tells the index.

        // lastIndex wala alag hota hai
        System.out.println(s.indexOf("l"));

        // built in methods

        //1 indexOf tells the index.
        // 2. toUpperCase uppercass all
        // 3 startsWith("") 
        // 4 endsWith("") 
        // 5 contains()
        // 6 compareTo () lexo graphically smaller 
        // 7 concate


        // lexographicall meaning dictionary mai jo pehle ata wo lexo graphically pehle hote 
         
        // s1.compareTo(s2);


        sc.close();
    }
}