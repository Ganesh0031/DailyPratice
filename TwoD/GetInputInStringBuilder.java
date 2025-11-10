package TwoD;

import java.util.Scanner;

public class GetInputInStringBuilder {
    public static StringBuilder reverse(StringBuilder sb){
        int i=0; int j=sb.length()-1;
        while(i<j){
            char ch=sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,ch);
            i++;
            j--;
        }
        return sb;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name:");
        StringBuilder sb=new StringBuilder(sc.nextLine());
        System.out.println(GetInputInStringBuilder.reverse(sb));
    }
}
