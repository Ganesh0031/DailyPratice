public class PushZerosEnd {
    public static void main(String[] args) {
        int []arr={22,33,0,2,0,2,0,33,55,0,44};
        int n=arr.length;
        for(int k=1;k<n;k++){
            for(int i=0;i<n-k;i++){
                if(arr[i]==0){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
