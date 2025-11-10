package Factorial;

public class SkipA {
    public static  void SkipPart(String s,String ans,int n){
        if(n<0){
            return;
        }
        SkipPart(s,ans,n-1);
        if(s.charAt(n)!='a'){
            ans+=s.charAt(n);
        }
        System.out.print(ans);
    }
    public static void main(String[] args) {
        String s="GaneshHaridas";
        SkipPart(s,"",s.length()-1);
    }
}
