public class StringBuilderWhichCarecterComeMaximum {
    public static void main(String[] args) {
        String s="aabbccccdddaa";
        char []ans=new char[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int idex=(char)c-97;
             ans[idex]++;
        }
        int n=ans.length;
        int max=Integer.MIN_VALUE;
        int idx=0;
        for(int i=0;i<n;i++){

            if(ans[i]>max){
                max=ans[i];
                idx=i;
            }
        }
        idx+=97;
        System.out.println((char)idx);




    }
}
