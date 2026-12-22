public class Plus {
    public static void main(String[] args) {
        String s = "Pakistan";
        s = s + "zindabad";
        System.out.println(s);
        s+=10;
        System.out.println(s);
        s+="\n";  
        s+="khan";
        System.out.println(s);


        System.out.println("Salman"+10+20);//Salman1020
        System.out.println(10+20+"Salman");//30Salman

        System.out.println('A'+2+"Salman");//67Salman
    }
}
