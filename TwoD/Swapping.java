package TwoD;

public class Swapping {
    public static void print(int [][]arr){
        int m=arr.length;
        int n=arr[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int [][]arr={{1,2,3,10},{4,5,6,11},{7,8,9,13},{14,15,16,17}};
        int m=arr.length;
        int n=arr[0].length;
        print(arr);
        for(int i=0;i<m;i++){
            for(int j=0;j<i;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        System.out.println();
        print(arr);
        for(int i=0;i<m;i++){
           int b=m-1; int a=0;
           while(a<b){
               int temp=arr[i][a];
               arr[i][a]=arr[i][b];
               arr[i][b]=temp;
               a++;
               b--;
           }


        }
        System.out.println();
        print(arr);
        System.out.println();
        for(int i=0;i<m;i++){
            int a=0,b=m-1;

            if(i%2!=0){
                while(b>=0) {
                    System.out.print(arr[i][b] +" ");
                    b--;
                }
            }
            else{
                while(a<m){
                    System.out.print(arr[i][a]+" ");
                    a++;
                }
            }
            System.out.println();
        }

    }
}
