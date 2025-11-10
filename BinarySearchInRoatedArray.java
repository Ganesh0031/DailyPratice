public class BinarySearchInRoatedArray {
    public  static  int BS(int []arr,int lo,int hi,int target){
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                lo=mid+1;
            }
            else{
                hi=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[]arr={1,3,5};
        int n=arr.length;
        int lo=1,hi=n-2;
        int pivote=-1;
        int target=0;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(arr[mid]>arr[mid+1]&& arr[mid]>arr[mid-1]){
                pivote=mid;
                break;
            }
            else if(arr[mid]>arr[mid-1]&&arr[mid]<arr[mid+1]){
                if(arr[mid]>arr[0]){
                    lo=mid+1;
                }
                else{
                    hi=mid-1;
                }

            }

        }
        int val=BS(arr,0,pivote,target);
        if(val!=-1){
            System.out.println(val);
        }
        else {
            val = BS(arr, pivote, n - 1, target);
            System.out.println(val);
        }
    }
}
