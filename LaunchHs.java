import java.util.HashSet;
import java.util.LinkedHashSet;

public class LaunchHs {

        public static void main(String []args){
           //avoid dublicated but arrange in prnot order from 
            HashSet hs=new HashSet();
            hs.add(100);
            hs.add(50);
            hs.add(150);
            hs.add(25);
            hs.add(125);
            hs.add(25);
            System.out.println(hs);

            LinkedHashSet lhs=new LinkedHashSet();
            lhs.add(100);
            lhs.add(100);
            lhs.add(50);
            lhs.add(150);
            lhs.add(25);
            lhs.add(125);
            System.out.println(lhs);
        }

    }
