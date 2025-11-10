package LinkedList;
class SLL{
    Node head;
    Node tail;
    int size;
    void add(int val){
        Node newTail=new Node(val);
        if(head==null && tail==null)head=tail=newTail;
        else {
            tail.next=newTail;
            tail=newTail;
        }
        size++;

    }
    void insertAtIndex(int idx,int val){
        Node temp=new Node(val);
        Node x=head;
        if(idx==0)insertAtHead(val);
        else if(idx==size)add(val);
        else if(idx>size){
            System.out.println("Invalid idx");
            return;

        }
        else{
            for(int i=0;i<idx-1;i++){
                x=x.next;
            }
             temp.next=x.next;
              x.next=temp;

        }
        size++;
    }
    void insertAtHead(int temp){
        Node newHead=new Node(temp);
        if(head==null && tail==null) tail=head=newHead;
        else{
             newHead.next=head;
             head=newHead;
            // tail=newHead;
        }
        size++;
    }
    void print(){
        Node temp=head;
        while (temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
    int getByIdex(int idx){
        Node temp=head;
        if(idx==0){
            return  head.val;
        }
        else if(idx>size){
            System.out.println("Invalid index");
            return -1;
        }
        else if(idx==size){
            return tail.val;
        }
        for(int i=0;i<idx;i++){
            temp=temp.next;
        }
        return  temp.val;

    }


}
public class SimpleImplementatioLinkedList {
    public static void main(String[] args) {
        SLL list=new SLL();
       list.insertAtHead(11);
       list.add(12);
       list.add(13);
       list.add(17);
       list.add(18);
       list.print();
        System.out.println();
       list.insertAtIndex(3,15);
       list.print();
        System.out.println();
        System.out.println(list.getByIdex(3));

    }
}
