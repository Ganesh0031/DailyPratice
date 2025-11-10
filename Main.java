import java.util.LinkedList;
import java.util.Queue;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
public class Main {
    public static void nthTerm(Node root ,int level,int target){
        if(root==null)return;
        if(level==target){
            System.out.print(root.val+" ");
        }
        nthTerm(root.left,level+1,target);
        nthTerm(root.right,level+1,target);

    }
    public static void levelOrder(Node root){
        Queue<Node>q=new LinkedList<>();
        if(root!=null){ q.add(root);}
        while(q.size()>=0){
             Node front=q.remove();
            System.out.print(front.val);
            if(front.right!=null) q.add(front.right);
            if(front.left!=null)q.add(front.left);

        }
    }
    public static void main(String[] args) {
       Node a=new Node(1);
       Node b=new Node(2);
       Node c=new Node(3);;
       Node d=new Node(4);
       Node e=new Node(5);
       Node f=new Node(6);
       Node g=new Node(7);
       Node h=new Node(8);
       a.left=b;a.right=c;
       b.left=d;b.right=e;
       c.left=f;c.right=g;
       g.left=h;
       //levelOrder(a);
        for (int i=0;i<=3;i++) {
            nthTerm(a, 0, i);
            System.out.println();
        }
    }
}