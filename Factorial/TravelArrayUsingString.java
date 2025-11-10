package Factorial;

public class TravelArrayUsingString {
    public static  void array(int []arr,int n){
        if(n<0){
            return;
        }
        array(arr,n-1);
        System.out.println(arr[n]);
    }
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7,8,9,11};
        array(arr,arr.length-1);
    }
}
