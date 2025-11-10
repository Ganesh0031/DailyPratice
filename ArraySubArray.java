import java.util.ArrayList;

public class ArraySubArray {
    public static void main(String[] args) {
        int []arr={1, 2, 3, 7, 5};
        ArrayList<Integer>ans=new ArrayList<>();
        int target=12;
      for(int i=0;i<arr.length-1;i++){
          int sum=0;
          for(int j=i;j<arr.length;j++){
              sum+=arr[j];
              if(sum==target){
                  System.out.println(i);
                  System.out.println(j);
                  break;
              }
          }
      }
      for(int i=0;i<ans.size();i++){
          System.out.println(ans.get(i));
      }
    }
}
