package AdvancedSorting;

public class QuickShort {
    public static void main(String[] args) {
        int []arr={6,3,2,7,1,9,4,6,8,9,6};
        int max=arr[0];
        int pivote=arr[0];
        int smallCount=0;
        for(int i=0;i<arr.length;i++){
            if(max>arr[i]){
                smallCount++;
            }
        }
        System.out.println(smallCount);
       int temp=arr[smallCount];
       arr[smallCount]=arr[0];
       arr[0]=temp;
        System.out.println(arr[0]);
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        int i=0; int j=arr.length-1;
        while(i<smallCount && j>smallCount){
            if(arr[i]<pivote){
                i++;
            }
           else if(arr[j]>=pivote){
                j--;
            }
            else {
                int temp1=arr[i];
                arr[i]=arr[j];
                arr[j]=temp1;

            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }


    }

}
