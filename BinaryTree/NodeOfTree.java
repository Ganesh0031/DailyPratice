package BinaryTree;
class Node{
    int val;
    Node right;
    Node left;
    Node(int val){
        this.val=val;
    }


}
public class NodeOfTree {
    public static void main(String[] args) {
        Node a=new Node(1);
        Node b=new Node (2);
        Node c=new Node(3);
        Node d=new Node(4);
        Node e=new Node(5);
        Node f=new Node(6);
        Node g=new Node(7);
        a.left=b;a.right=c;
        b.left=d;b.right=e;
        c.left=f;c.right=g;
     //   System.out.println(a.left.right.val);
        //print(a);
        System.out.println(sumOfTreeNode(a));
        System.out.println(productOfNonZero(a));
        System.out.println(productOfTree(a));
        System.out.println(maximum(a));
        System.out.println(minimum(a));
        System.out.println(count(a));
       print(a);
       invert(a);
        System.out.println();
       print(a);

    }
private  static  void print(Node root){
        if(root==null) return;
    System.out.print(root.val+" ");
    print(root.left);
    print(root.right);
}
private static int   sumOfTreeNode(Node root){
        if(root==null){
            return 0;
        }
       int sum=root.val+sumOfTreeNode(root.left)+sumOfTreeNode(root.right);
          return sum;
    }
    private static  int productOfTree(Node root){
        if(root==null){
            return 1;
        }
        return root.val*productOfTree(root.left)*productOfTree(root.right);

    }
    private  static int productOfNonZero(Node root){
        if(root==null){
            return 1;
        }
        int product=1;
        if (root.val!=0){
            product= root.val*productOfNonZero(root.left)*productOfNonZero(root.right);
        }
        return product;
    }
    private static int maximum(Node root){

        if(root==null){
            return Integer.MIN_VALUE ;
        }
       int max=Math.max(root.val,Math.max(maximum(root.left),maximum(root.right)));
        return max;
    }
    private  static int minimum(Node root){
        if(root==null){
            return Integer.MAX_VALUE;
        }
        int min=Math.min(root.val,Math.min(minimum(root.left),minimum(root.right)));
        return min;
    }
    private static int count(Node root){
        if(root==null){
            return 0;
        }

        int size=1+count(root.left)+count(root.right);
        return size;

    }
    private static void invert(Node root){
        if(root==null){
            return ;
        }
        Node temp=root.left;
        root.left=root.right;
        root.right=temp;
    }
}