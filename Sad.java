abstract  class m2{
    m2(){
        System.out.println("Hellow");
    }
    abstract void play();
}
class first extends  m2{

    void display(){
        System.out.println("First");
    }
    void play(){
        System.out.println("hellow");
    }
}
class  Second extends  first{
    void display(){
        System.out.println("second");
    }
}
public class Sad {
    public static void main(String[] args) {
        first f=new first();
        f.display();

    }
}
