package Queue1;
class DequeImpl{
    Node head;
    Node tail;
    int size;
    public void insertAtFront(int val){
        Node temp=new Node(val);
        if(head==null){
            head=tail=temp;
        }
        else{
            temp.next=head;
            head.prev=temp;
            head=temp;

        }
        size++;
    }
    public void insertAtRear(int val){
        Node temp=new Node(val);
        if(tail==null){
            head=tail=temp;
        }
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    public int removeAtFront(){
        int val=-1;
        if(head==null){
            System.out.println("Error found Not element present at end");
            return val;
        }
        else{
            val=head.val;
            head=head.next;
            head.prev=null;
        }
        size--;
        return val;
    }
    public  int removeAtRear(){
        int val=-1;
        if(tail==null){
            System.out.println("Error found Not element present at end");
            return val;
        }
        else{
            val= tail.val;;
            tail=tail.prev;
            tail.next=null;
        }
        size--;
        return val;
    }
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();

    }
}
public class DequeImp {
    public static void main(String[] args) {
        DequeImpl q=new DequeImpl();
        q.insertAtFront(10);
        q.insertAtFront(20);
        q.insertAtRear(30);
        q.insertAtRear(40);
        q.insertAtFront(5);
        System.out.println(q.removeAtRear());
        System.out.println(q.removeAtFront());
        System.out.println(q.size);
        q.print();
    }
}
