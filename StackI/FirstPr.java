package StackI;
class IStack{
    int []arr=new int[10];
    int idx=0;
    void push(int val){
        arr[idx]=val;
        idx++;
    }
    void peek(){
        System.out.println(arr[idx-1]);

    }
    void pop(){
        arr[idx]=0;
        idx--;

    }
    void display(){
        System.out.print("[");
        for(int i=0;i<idx;i++){
            System.out.print(arr[i]+",");
        }
        System.out.print("]");
        System.out.println();
    }
}
public class FirstPr {
    public static void main(String[] args) {


    }
}
