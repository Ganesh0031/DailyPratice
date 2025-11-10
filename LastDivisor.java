import java.util.ArrayList;
import java.util.Collections;

public class LastDivisor {
    public static void main(String[] args) {
        int []arr={16, 17, 4, 3, 5, 2};
        ArrayList<Integer>ans=new ArrayList<>();
        int n=arr.length;
        int first=arr[n-1];
        System.out.println(first);
        ans.add(first);
        for(int i=arr.length-2;i>=0;i--){
            if(first<=arr[i]){
                ans.add(arr[i]);
                first=arr[i];
            }


        }
        Collections.reverse(ans);
        for(int k=0;k<ans.size();k++){
            System.out.println(ans.get(k));

        }

    }
}
