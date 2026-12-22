public class Polymorphism {
    public static  class  Dog{
       void speak(){
        System.out.println("Bow Bow");
       }
        
    }
    public static  class  Cat{
       void speak(){
        System.out.println("Meaw Meaw");
       }
        
    }
    public static  class  Lion{
       void speak(){
        System.out.println("GRRRR Grrr");
       } 
    }
    public static  class  Human{
       void speak(){
          System.out.println("Good morning");
       }
        
    }
    public static void main(String[] args) {
        Human kashif = new Human();
        Dog d = new Dog();
        Cat c = new Cat();
        Lion l = new Lion();

        kashif.speak();
        d.speak();
        c.speak();
        l.speak();
    }
}
