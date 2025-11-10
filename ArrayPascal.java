import java.util.ArrayList;
import java.util.List;

public class ArrayPascal {
    public static void main(String[] args) {
        List<List<Integer>>ans=new ArrayList<>();
        int row=5;
        for(int i=0;i<=33;i++){
            List<Integer>temp=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0 || i==j ){
                    temp.add(1);
                }
                else{
                    temp.add(ans.get(i-1).get(j)+ans.get(i-1).get(j-1));
                }
            }
            ans.add(temp);
        }
        System.out.println(ans.get(row));
    }
}
