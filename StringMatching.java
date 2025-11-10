public class StringMatching {
    public static void main(String[] args) {
        String a="hello";
        String b="ll";
        int n=a.length();
        int m=b.length();
        int i=0,j=0;
        if(n>m){
            while(i<n){
                char ch1=a.charAt(i);
                char ch2=b.charAt(j);
                if(ch1!=ch2){
                    i++;
                }
                else{
                    break;
                }

            }
        }
        System.out.println(i);
    }
}
