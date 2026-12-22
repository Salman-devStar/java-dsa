// encapsultion -> data hiding

class Student{
    String name; // null
    private int rno; // 0
    double cgpa;// 0.0


    private void print(){// getter
        System.out.println(name+" "+rno+" "+cgpa);
    }
    
    int getRno(){ // getter
        return rno;
    }

    void setRno(int x){// setter
        rno = x;
    }

    public void p(){
        print();
    }

}

public class PrivateKeyword{
    
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.p();
        System.out.println(s1.getRno());

        s1.setRno(54);
        System.out.println(s1.getRno());
        
    }
}