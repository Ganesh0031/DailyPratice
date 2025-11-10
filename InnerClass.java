
class A{

     class B{
        public void config(){
            System.out.println("Inner class");
        }
    }


}
public class InnerClass {
    public static void main(String[] args) {
        A obj=new A();
       // obj=obj.new B();
    }
}
