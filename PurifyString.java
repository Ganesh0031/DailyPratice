public class PurifyString {
    public static void main(String[] args) {
        String []str={"22","3232232","00000000000000222","3","6666666676570"};
        int n=str.length;
        String max=str[0];
        for(int i=0;i<n;i++){
            max=maxi(max,str[i]);

        }
        System.out.println(max);
    }
    public static  String maxi(String a,String b){
         String s=purify(a),t=purify(b);
         if(s.length()>t.length())return a;
         if(t.length()>s.length())return b;
         for(int i=0;i<s.length();i++){
             if(s.charAt(i)!=t.charAt(i)) {
                 if(s.charAt(i)>t.charAt(i))return a;
                 else return  b;

             }
         }
         if(a.length()>=b.length())return a;
         else return  b;

    }
    public static  String purify(String a){
        for(int i=0;i<a.length();i++){
            if(a.charAt(i)!='0') return a.substring(i);
        }
        return  a;
    }
}
