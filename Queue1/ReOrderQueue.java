package Queue1;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class ReOrderQueue {
    public static void halfRemove(Queue<Integer>que,Stack<Integer>st){
        int n=que.size()/2;
        for(int i=0;i<n;i++){
            st.push(que.remove());
        }
    }
    public static void queueAdd(Queue<Integer>que,Stack<Integer>st){
        while(!st.isEmpty()){
            que.add(st.pop());
        }
    }
    public static void stackAdd(Queue<Integer>que,Stack<Integer>st){
        while(!que.isEmpty()){
            st.push(que.remove());
        }
    }
    public static void reOrderQue(Queue<Integer>que,Stack<Integer>st){
        while(!st.isEmpty()){
            que.add(st.pop());
            que.add(que.remove());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> que=new ArrayDeque<>();
        que.add(1); que.add(2); que.add(3); que.add(4); que.add(5); que.add(6); que.add(7); que.add(8);
        Stack<Integer>st=new Stack<>();
        System.out.println();
        halfRemove(que,st);
        queueAdd(que,st);
        halfRemove(que,st);
        reOrderQue(que,st);
        stackAdd(que,st);
        queueAdd(que,st);
        System.out.println(que);
    }
}
