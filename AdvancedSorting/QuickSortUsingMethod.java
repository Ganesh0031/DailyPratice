package AdvancedSorting;

public class QuickSortUsingMethod {
    public static  void print(int []arr){
        for (int ele:arr){
            System.out.print(ele+" ");
        }
    }
    public  static  void swap(int i,int j){
      int temp=i;
      i=j;
      j=temp;
    }
    public static  int findElement(int []arr){
            int n=arr.length;
            int pivote=arr[0];
            int pivoteIdx=0;
            for(int i=0;i<n;i++){
                if(pivote>=arr[i]){
                    pivoteIdx++;
                }
        }
            swap(arr[pivoteIdx],arr[0]);
            int i=0;int j=n-1;
            while(i<j){
                if(arr[i]<=pivote){
                    i++;
                }
                else if(arr[j]>pivote){
                    j--;
                }
                else if(arr[i]>pivote && arr[j]<pivote){
                    swap(arr[i],arr[j]);
                }
            }
            return pivoteIdx;
    }
    public static  void quickShort(int []arr,int lo, int hi){
        if(lo>=hi){
            return;
        }
        int index=findElement(arr);
        quickShort(arr,lo,index-1);
        quickShort(arr,index+1,hi);
    }
    public static void main(String[] args) {
        int []arr={5,45,4,54,33,33,23,43,434,34,34,3,4};
        print(arr);
        quickShort(arr,0,arr.length-1);
        System.out.println();
        print(arr);

    }
}
