public class CompresiveString {
    public static void main(String[] args) {
        String s="aabbbbbccccdddaaa";
        int n=s.length();
        String ans="";
        int j=0;int i=0;
        while (j<n){
            if(s.charAt(i)==s.charAt(j)){
                j++;
            }
            else{
                ans+=s.charAt(i);
                ans+=j-i;
                i=j+1;
                j=i;
            }

        }
        ans+=s.charAt(i);
        ans+=j-i;
        System.out.println(ans);
    }
}
