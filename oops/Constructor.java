public class Constructor {
    public static class Student{
        String name;
        int rno;
        double cgpa;
        // method overloading
        // compile time Polymorphism
        
        Student(){  // default constructor

        }
        Student(String name, int rno,double cgpa){
            this.name = name;
            this.rno = rno;
            this.cgpa = cgpa;
        }
        void print(){
            System.out.println(name+" "+rno+" "+cgpa);
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student("salman", 29, 3.38);
        s1.print();

    }
}
