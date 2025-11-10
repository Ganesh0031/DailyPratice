package Factorial;

import java.util.Scanner;

public class PermutationCombination {
    public static  void StringBinary( String ans,int n){
        int m=ans.length();
        if(m==n){
            System.out.println(ans);
            return;
        }

        if(m==0 || ans.charAt(m-1)=='0'){
            StringBinary(ans+1,n);
            StringBinary(ans+0,n);
        }
        else{
            StringBinary(ans+0,n);
        }

    }

    public static void main(String[] args) {
       int i=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        StringBinary("",n);

    }
}
