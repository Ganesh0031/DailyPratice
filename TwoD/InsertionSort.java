package TwoD;

public class InsertionSort {
    public static void main(String[] args) {
        int []arr={7,4,1,10,2,44,23,2,21,5};
        int n=arr.length;
        for(int i=1;i<n;i++){
            for(int j=i;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
                else break;
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
