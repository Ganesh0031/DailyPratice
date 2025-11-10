package Factorial;

public class OneToN {
    public static void val(int n){
        if(n==0){
            return;
        }
        val(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        val(10);

    }
}
