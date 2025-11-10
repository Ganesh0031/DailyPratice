package Factorial;

import java.util.Scanner;

public class Parenthisis {
    public static  void par(int open ,int close,int n,String ans){
        if(ans.length()==2*n){
            System.out.println(ans);
            return;
        }
       if(n<open) par(open+1,close,n,ans+"(");
       if(close<open) par(open ,close+1,n,ans+")");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        par(0,0,n,"");

    }
}
