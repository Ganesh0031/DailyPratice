public class StringChecker {
    public static void main(String[] args) {
        String []arr= {"aaa","aa","aaa"};
        String finalans="";
        int min=arr[0].length();
        for(int i=0;i<arr.length-1;i++){
            String ans="";
            String first=arr[0];
            String second=arr[i+1];
            min=Math.min(min,second.length());
            System.out.println(min);
            for(int j=0;j<min;j++){
                char ch=first.charAt(j);
                char ch2=second.charAt(j);
                if(ch!=ch2){
                    break;
                }
                else{
                    ans+=ch;
                }
            }
            finalans=ans;

        }
        System.out.println(finalans);
      }
}
