public class passClasstoMethods {
    public static  class Car{
        double length;
        String name;
        int seats;
        int torque;
        String type;

        void print(){
            System.out.println(seats+" "+name+" "+seats +" "+torque+" "+type);
        }
        
    }
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.length = 3.99;
        c1.name = "Kis sonet";
        c1.seats = 5;
        c1.torque = 178;
        c1.type = "SUV";
        // System.out.println(c1.seats);
        // change(c1);
        // System.out.println(c1.seats);
        c1.print();
        
    }
    public static void change(Car c1){
        c1.seats = 6;

    }
}
