public class LowerBoundProblem {
    public static void main(String[] args) {
        int []arr={10,20,20,22,30,30,40,50,60,44,55};
        int n=arr.length;
        int target=24;
        int lb=n;
        int lo=0;int hi=n-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(arr[mid]>=target){
                lb=Math.min(lb,mid);
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        System.out.println(lb);
    }
}
