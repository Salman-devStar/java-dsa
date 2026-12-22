public class ComplexPart {
    public static class complexNumber{ // z1 = x + yi
        int x;
        int y;

        complexNumber(int x, int y){
            this.x = x;
            this.y = y;
        }

        void print(){
            if(y<0){
                System.out.println(x+" - "+-1*y+"i");
            }else{
                System.out.println(x+" + "+y+"i");
            }
        }

        void add(complexNumber z){
            x += z.x;
            y += z.y;
        }

        void multiply(complexNumber z){
           x = x*z.x - y*z.y;
           y = x*z.y + y*z.x;
        }
        // constructor
        //print
        // add
        // multiply
    }
    public static void main(String[] args) {
        complexNumber c1 = new complexNumber(2, -5);
        complexNumber c2 = new complexNumber(3, 4);
        complexNumber c3 = new complexNumber(4, -15);
        System.out.print("print c1: ");
        c1.print();
        System.out.print("print c2: ");
        c2.print();
        // c3.print();
        
        System.out.print("after addition c1 and c2 : ");
        c1.add(c2);


        System.out.print("print c1: ");
        c1.print();
        System.out.print("print c2: ");
        c2.print();
        System.out.print("after multipliction c1 and c2 : ");
        c1.multiply(c2);
        c1.print(); 
    }
}
