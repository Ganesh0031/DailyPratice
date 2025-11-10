public class ReverseArrayJava {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6,7,8,9,10};
        int i=0,j=arr.length-1;
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        System.out.println();
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }

}
