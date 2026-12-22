
class Cricketer{
    final String country = "Pakistan";// basically constant cannot be changed
    static String country2;// sharable variable common varible in all objects;
    int runs;
    String name;
    double avg;
}
public class FinalAndStatic {
    
    public static void main(String[] args) {
        Cricketer c1 = new Cricketer();
        Cricketer c2 = new Cricketer();
        Cricketer c3 = new Cricketer();
        c1.country2 = "Pakistan";
        System.out.println(c1.country2);
        System.out.println(c2.country2);
        System.out.println(c3.country2);
    }
}
