package Queue1;
class Node{
    int val;
    Node next;
    Node prev;
    Node(int val){
        this.val=val;
    }
}
class LinkedImpl{
    int size;
    Node head;
    Node tail;
    public void add(int val){
        Node temp=new Node(val);
        if(head==null){
            head=tail=temp;
        }
        else{
            temp.next=head;
            head=temp;

        }
        size++;
    }
    public void poll(){
        if(head==null){
            System.out.println("ERROR!!! Beacuse of the Linked List Empty");
        }
        Node temp=head;
         while(temp.next!=tail){
             temp=temp.next;
         }
         tail=temp;
         tail.next=null;
         size--;
    }
    public void print(){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class LinkedListImp {
    public static void main(String[] args) {
        LinkedImpl node=new LinkedImpl();
        node.add(10);
        node.add(20);
        node.print();
    node.poll();
      node.print();
      node.add(30);
      node.add(40);
      node.print();
      node.poll();
      node.print();
      node.poll();
      node.print();


    }
}
