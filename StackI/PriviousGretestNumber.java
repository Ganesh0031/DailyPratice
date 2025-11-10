package StackI;

import java.util.Stack;

public class PriviousGretestNumber {
    public static  void prevGreter(int []arr,int n){
        int []ans=new int[n];
        Stack<Integer>st=new Stack<>();
        ans[0]=-1;
        st.push(arr[0]);
        System.out.print("-1 ");
        for(int i=1; i<n;i++){

            while (!st.isEmpty() && arr[i]>=st.peek()){
                 st.pop();
            }
            if(st.isEmpty()){
                System.out.print("-1 ");
            }
            else{
                System.out.print(st.peek()+" ");
            }
            st.push(arr[i]);
        }


    }
    public static void main(String[] args) {
        int []arr={10,4,5,20,40,12,30};
        int n=arr.length;
        prevGreter(arr,n);
    }
}
