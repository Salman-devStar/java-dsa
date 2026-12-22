public class towerOfHanoi{
    public static void main(String[] args) {
        hanoi(3, 'A', 'B', 'C');
    }

    public static void hanoi(int n, char a, char b , char c){
        if(n==0) return;
        hanoi(n-1, a, c, b);// n-1 disks from A to B via C
        System.out.println(a+" -> "+c);// largest a to c 
        hanoi(n-1, b, a, c);
    }
}