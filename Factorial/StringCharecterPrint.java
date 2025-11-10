package Factorial;

public class StringCharecterPrint {
    public static void StringPart(String s,int n){
        if(n<0){
            return;
        }
        StringPart(s,n-1);
        System.out.print(s.charAt(n));

    }
    public static void main(String[] args) {
        String s="Ganesh";
        int n=s.length();
        StringPart(s,n-1);

    }
}
