public class TwOOnesShort {
    public  static  void swap(int []arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int []arr={1,2,1,1,0,1,0,1,2,2,1,0,1};
        int n=arr.length;
        int lo=0,mid=0,hi=n-1;
        while (mid<=hi ){
            if(arr[mid]==0){
                swap(arr,lo,mid);
                lo++;
                mid++;

            }
            else if(arr[mid]==1){
                mid++;
            }
            else {
                swap(arr,mid,hi);
                hi--;
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
