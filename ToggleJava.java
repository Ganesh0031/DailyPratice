public class ToggleJava {
    public static void main(String[] args) {

        String s="GaneshHaridas";
        String ans="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int ascii=(int)ch;
            if(ascii>64 && ascii<91){
                ascii+=32;
                ch=(char)ascii;

            }
          else if(ascii>96 && ascii<122){
                ascii-=32;
                ch=(char)ascii;
            }
          ans+=ch;

        }
        System.out.println(ans);
    }
}
