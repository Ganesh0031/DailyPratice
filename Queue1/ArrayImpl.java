package Queue1;

class Que{

    int f=0;
    int r=0;
    int size=0;
    int []arr=new int[5];
    public void  add(int val){
        arr[r]=val;
        r++;
        size++;
    }
    public void poll(){
        arr[f]=0;
        f++;
        size--;
    }
    public  void print(){
        for(int i=f;i<r;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public boolean isEmpty(){
        if(r==f){
            return true;
        }
       return false;
    }
    public boolean isFull(){
        if(r==arr.length){
            return true;
        }
        else {
            return false;
        }
    }
}
public class ArrayImpl {
    public static void main(String[] args) {
        Que que=new Que();
        que.add(1);
        que.add(2);

        que.print();
        que.poll();

        que.print();
        que.poll();
        System.out.println(que.size);
        que.add(20);
        que.print();
        System.out.println(que.isEmpty());


    }

}

