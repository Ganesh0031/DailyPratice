package Queue1;

import java.util.ArrayDeque;
import java.util.Queue;

public class SlidingWindow {
    public static void main(String[] args) {
        int []arr={-1,2,3,-6,16};
        int k=3;
        int []ans=new int[arr.length];
        Queue<Integer>que=new ArrayDeque<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                que.add(arr[i]);
            }
        }
        for(int i=0;i<arr.length-k+1;i++){
            if(que.size()!=0&& que.peek()<=i){
                que.remove();
            }
           if(que.size()!=0 && que.peek()<=i+k-1) ans[i]=ans[que.peek()];
        }
        for(int ele:ans){
            System.out.print(ele+" ");
        }
    }
}
