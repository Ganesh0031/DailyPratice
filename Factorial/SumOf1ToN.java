package Factorial;

public class SumOf1ToN {
    public static int sum(int val){
        if(val==0){

            return 0;
        }
       int num=  val+sum(val-1);
        return num;

    }
    public static void main(String[] args) {
        System.out.println(sum(5));

    }
}
