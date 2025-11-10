package Factorial;

public class SumOf {
    public static void main(String[] args) {
        int []arr={-1, 0, 8, 4};
        int i=0;int j=0;
        int sum=0;
        while(j<=arr.length){
            sum+=arr[i];
            if(sum<0){
                sum+=arr[j];
                i=j;
                j=i+1;
            }
            j++;
        }
        System.out.println(sum);
        int d=0;
        d-=1;
        System.out.println(d);
        if(d<0){
            System.out.println("he");
        }
    }
}
