package TwoD;

public class NGE {
    public static void main(String[] args) {
        int []arr={12,8,60,37,2,49,16,28,21};
        int n=arr.length;
        int max=arr[n-1];
        arr[n-1]=-1;
        for(int i=n-2;i>=0;i--){
            if(arr[i]>max){
                int temp=arr[i];
                arr[i]=max;
                max=temp;
            }
            else{
                arr[i]=max;
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
