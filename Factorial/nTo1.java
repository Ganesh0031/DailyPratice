package Factorial;

public class nTo1 {
    public  static  void nToOne(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        nToOne(n-1);
    }
    public static void main(String[] args) {
        nToOne(10);

    }
}
