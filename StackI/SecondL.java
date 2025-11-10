package StackI;
class  Node{
    Node next;
    int val;
    Node(int val){
        this.val=val;
    }

}
class LL{
    Node head=null;
    Node tail=null;
    int size=0;
    void push(int val){
         Node temp=new Node(val);
         if(head==null )head=tail=temp;
         else{
             tail.next=temp;
             temp=tail;

         }
         size++;
    }
    void pop(){
        if(head==null){
            System.out.println("stack is empty");
        }
        else{
            System.out.println(head.val);
            head=head.next;
        }
        size--;

    }
    void peek(){
        System.out.println(head.val);
    }
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }

}
public class SecondL {
    public static void main(String[] args) {
        LL st=new LL();
        st.push(10);
        st.push(20);
        st.display();

    }
}
