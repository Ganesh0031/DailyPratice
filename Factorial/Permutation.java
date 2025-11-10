package Factorial;

public class Permutation {
    public static  void Per(String s,String ans){
        if(s.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            String lefts=s.substring(0,i);
            String right=s.substring(i+1);
            Per(ans+ch,lefts+right);
        }
    }
    public static void main(String[] args) {
        String s="abc";
        String ans="";
        Per(s,ans);

    }
}
