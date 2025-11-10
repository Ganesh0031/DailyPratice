//import java.lang.classfile.Interfaces;
@FunctionalInterface
interface  d{
    void display();
}
@FunctionalInterface
interface Mul{
    int add(int a,int b);
}
public class WrapperClass {
    public static void main(String[] args) {
        d d=()->{
            System.out.println("Hello");
        };
        d.display();
        Mul mul=(a,b)->a+b;
        System.out.println(mul.add(10,20));
    }

}
