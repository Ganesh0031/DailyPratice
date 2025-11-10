public class ReverseArray {
    public static void main(String[] args) {

        int []arr={11,22,33,44,55,66,77,88};
        int low=0;
        int high=arr.length-1;
        while(low<high){
            int temp=arr[low];
            arr[low]=arr[high];
            arr[high]=temp;
            low++;
            high--;

        }
        for(int i=0;i<arr.length/2;i++){
            int j=arr.length-1-i;
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
