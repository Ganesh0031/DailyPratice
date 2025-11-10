package AdvancedSorting;

import java.util.Arrays;

public class AdvanceMargeSort {
    public  static  void  print(int []arr){
        for(int ele:arr){
            System.out.print (ele+" ");
        }
    }
    public static  void sort(int []a,int [] b,int []ans){
        int m=a.length;
        int n=b.length;
        int i=0,j=0,k=0;
        while(i<m && j<n){
            if(a[i]<=b[j]){
                ans[k]=a[i];
                i++;
            }
            else{
                ans[k]=b[j];
                j++;
            }
            k++;
        }
        if(i==m){
            while(j<n){
                ans[k]=b[j];
                j++;
                k++;
            }
        }
        if(j==n){
            while(i<m){
                ans[k]=a[i];
                k++;
                i++;
            }
        }
    }
    public static void merge(int []arr){
        int n=arr.length;
        if(n==1)return;
        int []a=new int[n/2];
        int []b=new int[n-n/2];
        for(int i=0;i<n/2;i++){
            a[i]=arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i]=arr[i+n/2];

        }

        merge(a);
        merge(b);
        sort(a,b,arr);



    }
    public static void main(String[] args) {
        int[]arr={1,3,2,32,232,322,32,32,2,32};
        merge(arr);
        print(arr);

    }
}
