public class PrintAllSubString {
    public static void main(String[] args) {
        String s="abc";
        int n=s.length();
//       for(int i=0;i<n;i++){
//           for(int j=i;j<n;j++){
//               String d="";
//               for(int k=i;k<=j;k++) {
//                   char ch=s.charAt(k);
//                   d+=ch;
//               }
//               System.out.print(d+" ");
//           }
//       }
        for(int i=0;i<=n;i++){
            for(int j=i;j<=n;j++){
                System.out.println(s.substring(i,j)+" ");
            }
        }
    }
}
