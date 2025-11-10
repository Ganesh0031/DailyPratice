public class SortedOrNot {
    public static  boolean sorted(int []arr){
        int n=arr.length;
         int i=0,j=i+1;
         while(j<n){
                if(arr[j]>arr[i]){ i++;j++;}
                else{return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int []arr={11,33,54,35,44,55,66};
       if(sorted(arr)){
           System.out.println("Sorted");
       }
       else{
           System.out.println("UnSorted");
       }
    }
}
