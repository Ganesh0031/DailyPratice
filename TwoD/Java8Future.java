package TwoD;
@FunctionalInterface
interface MyInterface{
    public void sayHello();
    default void pay(){
        System.out.println("Hello");
        say();
        play();
    }
    static void play(){
        System.out.println("Play");
    }
    private  void say(){
        System.out.println("say");
    }

}
public class Java8Future {
    public static void main(String[] args) {
    }
}
