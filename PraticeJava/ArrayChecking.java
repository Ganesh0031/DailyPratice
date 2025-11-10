package PraticeJava;

import java.util.Arrays;
class Parent{
    public void cry(){
        System.out.println("Parent cry");
    }
   final public void parent(){
        System.out.println("Parent3");
    }
}
class Child extends  Parent{
    public void  cry(){
        System.out.println("Child1 is Cry");
    }
//    public  void parent(){
//        System.out.println();
//    }
}
class Child2 extends Parent{
    public void cry(){
        System.out.println("child 2 is cry ");
    }
    public void c2(){
        System.out.println("chidl4");
    }
}

public class ArrayChecking {
   // int static  a;

    public static void main(String[] args) {
        Parent c1=new Parent();
        c1.cry();
        c1=new Child();
        c1.cry();
        c1=new Child2();
        c1.cry();
        c1.parent();


    }
}
