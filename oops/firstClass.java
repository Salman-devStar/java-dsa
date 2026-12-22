public class firstClass{
    public static class Student{
        String name;
        int age;
        double cgpa;

        void print(){
            System.out.println(name+" "+age+" "+cgpa);
        }
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "salman";
        s1.age = 22;
        s1.cgpa = 3.38;

        System.out.println("Name  age  cgpa");
        // System.out.println(s1.name + " "+s1.age+" "+s1.cgpa);
        s1.print(); 

        s1.cgpa = 4.4;
    }
}