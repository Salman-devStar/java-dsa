public class function{
    public static void main(String[] args){
        System.out.println("this is main function");
        print();
        System.out.println("this is main function");

    }


    public static void print(){
        System.out.println("this is print function");
        for(int i=1; i<=10; i++){
            System.out.print(i+" ");
        }
    }

    
}