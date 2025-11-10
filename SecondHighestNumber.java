public class SecondHighestNumber {
    public static void main(String[] args) {
        int []arr={21,12,12,43,553,4,3,23,23,54,64};
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){

            max=Integer.max(max,arr[i]);
        }
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
           if(arr[i]<max){
               smax=Math.max(smax,arr[i]);
           }
        }
        System.out.println("The maximum number is "+ max);
        System.out.println("The second Heigest number is "+smax);
    }
}
