package Queue1;

import java.util.ArrayDeque;
import java.util.Queue;

public class Simpl {
    public static void main(String[] args) {
        Queue<Integer>que=new ArrayDeque<>();
        que.add(1);
        que.add(2);
        que.add(3);
        System.out.println(que);
        que.remove();
        System.out.println(que);
        que.poll();
        System.out.println(que  );
    }
}
