package TwoD;

public class FindMaximumNumber {
    public static void main(String[] args) {
        int [][]ans={{323,32,23},{34,5,3},{4444,5,66}};
        int max=ans[0][0];
        for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans[0].length;j++){
                if(ans[i][j]>max){
                    max=ans[i][j];
                }
            }
        }
        System.out.println(max);
    }
}
