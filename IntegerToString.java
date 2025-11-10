import java.util.Scanner;

public class IntegerToString {
    public static void main(String[] args) {
        String s="";
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        s+=a;
        System.out.println(s);
    }
}
