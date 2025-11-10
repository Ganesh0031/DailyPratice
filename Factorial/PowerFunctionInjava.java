package Factorial;

public class PowerFunctionInjava {
    public  static int pow(int a,int b){
        if(b==0){
            return 1;
        }
        int ans= a*pow(a,b/2);
        return ans+ans;

    }
    public static void main(String[] args) {
        System.out.println(pow(2,2));

    }
}
