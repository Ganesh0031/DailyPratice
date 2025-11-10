import java.util.Arrays;

public class CheckDublicatedNumber {
    public static void main(String[] args) {
        int []arr={2, 30, 2, 15, 20, 30, 15};
        Arrays.sort(arr);
        for(int ele:arr){
            System.out.println(ele+" ");
        }
        System.out.println();
        int n=arr.length;
        int i=0;
        int j=1;
        while(j<n-1){
            if(arr[i]==arr[j]){
                i=j+1;
                j=i+1;
            }
            else{
                System.out.println(arr[i]);
                break;
            }

        }


    }
}
