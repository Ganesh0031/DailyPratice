public class Swap {
    public static  void swap(int []arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int []arr={22,33,11,122,112,11};
        int n=arr.length;
        for(int i=n-1;i>0;i--){
            int min=Integer.MIN_VALUE;
            int idx=-1;
            for(int j=i-1;j>=0;j--){
                if(arr[j]>min){
                    idx=j;
                    min=arr[j];
                }
            }
            swap(arr,idx,i);
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
