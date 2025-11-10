package Factorial;

public class Mazepath {
    public static int maze(int i,int j,int m, int n){
       if(i==m-1 || j==n-1){
           return  1;
       }
       int rigth=maze(i+1,j,m,n);
       int left=maze(i,j+1,m,n);
       return rigth+left;
    }
    public static void main(String[] args) {
        int m=3,n=7;
        System.out.println( maze(0,0,m,n));
    }
}
