public class upperBoundProgram {
    public static void main(String[] args) {
        int[]arr={5,7,7,8,8,10};
        int n=arr.length;
        int ub=n;
        int lo=0;int hi=n-1;
        int target=8;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(arr[mid]>target){
                ub=Math.min(ub,mid);
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        System.out.println(ub);
    }
}
