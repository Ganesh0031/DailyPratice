package AdvancedSorting;

import java.util.Arrays;

public class MergeSort {
    public static  void sort(int []a,int [] b){
        Arrays.sort(a);
        Arrays.sort(b);
        int m=a.length;
        int n=b.length;
        int []ans=new int[m+n];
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
        for(int ele:ans){
            System.out.print(ele+" ");
        }
    }
    public static void main(String[] args) {
        int []a={1,2,343,2323,343,4,3};
        int []b={2,21,21,12,12};
        sort(a,b);
    }
}
