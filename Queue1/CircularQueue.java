package Queue1;
class Queu{
    int front =-1;
    int rear =-1;
    int size=0;
    int []arr=new int[5];
    public void add(int val){
        if(size==arr.length){
            System.out.println("the size is full");
            return;
        }
        else if(size==0){
            front=rear=0;
            arr[0]=val;
        }
        else if(rear<arr.length-1){
            arr[++rear]=val;
        }
        else if(rear==arr.length-1){
            rear=0;
            arr[0]=val;
        }
        size++;
    }
    public int remove(){
        int val=-1;
        if(size==0){
            System.out.println("Queue is Empty");
            return val;
        }
        else {
            val=arr[front];
            if(front== arr.length-1)front=0;
            else front++;

        }
        size--;
        return  val;
    }
    public int peek(){
        if(size==0){
            System.out.println("Queue is empty");
            return -1;
        }
        else return arr[front];
    }
    public void display(){
        if(size==0){
            System.out.println("Queue is empty");
            return ;
        }
        else if(front <=rear){
            for(int i=0;i<=rear;i++){
                System.out.print(arr[i]+" ");

            }
        }
        else {
            for (int i=front;i<arr.length-1;i++){
                System.out.print(arr[i]+" ");
            }
            for(int i=0;i<rear;i++){
                System.out.println(arr[i]+" ");
            }
        }
    }
    public boolean isEmpty(){
        if(size==0){
            return true;
        }
        return false;
    }
}

public class CircularQueue {
    public static void main(String[] args) {
       Queu q=new Queu();
       q.display();
        System.out.println(q.size);
        q.add(10);
        q.add(20);
        q.add(30);
        System.out.println(q.size);
        q.display();


    }
}

