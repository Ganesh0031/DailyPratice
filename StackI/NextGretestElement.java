package StackI;

import java.util.Stack;

public class NextGretestElement {
    public static void main(String[] args) {
    int []arr={1,5,3,2,4};
    for(int ele:arr){
        System.out.print(ele+" ");
    }
    int n=arr.length;
    int max=arr[n-1];
    arr[n-1]=-1;
    int j=n-2;
    while(j>=0){
        if(arr[j]<max){
            arr[j]=max;
            j--;
        }
        else{
            max=arr[j];
            arr[j]=-1;
            j--;

        }
    }
        System.out.println();
    for(int ele:arr){
        System.out.print(ele+" ");
    }

 }
}
