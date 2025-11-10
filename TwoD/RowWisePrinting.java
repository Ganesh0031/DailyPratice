package TwoD;

public class RowWisePrinting {
    public static void main(String[] args) {
        int [][]arr={{11,12},{32,33},{56,90},{99,55}};
        int n=arr.length;
        int m=arr[0].length;
        for(int i=0;i< m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
