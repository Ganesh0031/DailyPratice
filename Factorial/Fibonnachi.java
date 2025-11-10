package Factorial;

public class Fibonnachi {
    public static int fact(int n){
        if (n==0){
            return 1;
        }
        int val=n*fact(n-1);
        return val;

    }
    public static void main(String[] args) {
        int val=4;
        fact(val);

    }
}
