import java.util.Scanner;

public class SetAllEvenPositionAtA {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String");
        String s=sc.nextLine();
        String ans="";
        for(int i=0;i<s.length();i++){
            if(i%2==0)ans+='a';
            else ans+=s.charAt(i);
        }
        System.out.println(ans);
    }
}
