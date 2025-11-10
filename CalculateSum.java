public class CalculateSum {
    public static void main(String[] args) {
        int[]arr={3,3,3,4,56,6,7,8};
        int n=arr.length;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
    }
}
