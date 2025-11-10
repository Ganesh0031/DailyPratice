public class Filling {
    public static void print(int [][]arr){
        int m=arr.length;
        int n=arr[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
            }
        System.out.println();

    }
    public static void main(String[] args) {
        int [][] f={{0,0,1,1},{1,0,1,1,0},{1,1,0,0}};
         int m=f.length;
         int n=f[0].length;
         print(f);
         for(int i=0;i<m;i++){
             if(f[i][0]==0){
             for(int j=0;j<n;j++){
                    if(f[i][j]==0) f[i][j]=1;
                    else f[i][j]=0;

                 }



             }
         }
         print(f);
         for(int i=0;i<n;i++){
             int countZero=0;
             int countOnes=0;
             for(int j=0;j<m;j++){
                 if(f[j][i]==0) countZero++;
                 else countOnes++;
             }
//             System.out.println(" no of zeros "+i+" "+ countZero);
//             System.out.println("no of Ones  "+i +" "+ countOnes);

             if(countZero>countOnes){
                 for(int j=0;j<m;j++){
                     if(f[j][i]==0)f[j][i]=1;
                     else f[j][i]=0;
                 }

             }
         }
         print(f);

    }
}
