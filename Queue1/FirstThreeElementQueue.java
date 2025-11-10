package Queue1;

import com.sun.security.jgss.GSSUtil;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class FirstThreeElementQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        int reverse=2;
        Stack<Integer>st=new Stack<>();
        System.out.println(q);
        for(int i=0;i<reverse;i++){
            st.push(q.remove());

        }
        System.out.println(q);
        while (!st.isEmpty()){
            q.add(st.pop());
        }
        System.out.println(q);
        for(int i=0;i<q.size()-reverse;i++){
            int val=q.remove();
            q.add(val);

        }
        System.out.println(q);
    }

}
