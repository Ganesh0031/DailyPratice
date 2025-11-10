package Factorial;

import java.util.ArrayList;

public class Subset {
    static ArrayList<String>arr=new ArrayList<>();
    public static  void printsubset(String s,int i,String ans){
        if(i==s.length()){
            arr.add(ans);
            return;
        }
        char ch=s.charAt(i);
        printsubset(s,i+1,ans+s.charAt(i));//take
        printsubset(s,i+1,ans);//no take
    }
    public static void main(String[] args) {
        String s="abc";

        printsubset(s,0,"");
        arr.remove(arr.size()-1);
        System.out.println(arr);


    }
}
