package AdvancedSorting;

public class InversionCount {

    public  static  void marge(int []a,int []b,int []arr){
        int i=0;int j=0;int k=0;
        int m=a.length;int n=b.length;
        int count=0;
        while(i<m && j<n){
            if(arr[i]<arr[j]){
                count++;
                arr[k]=arr[i];
                i++;

            }
            else {
                arr[k]=arr[j];
                j++;
            }
            k++;
        }
        if(i==m){
            while(j<n){
                arr[k]=arr[j];
                j++;k++;
            }
        }
        if(j==n){
            while(i<m){
                arr[k]=arr[i];
                i++;
                k++;
            }
        }
        System.out.println(count);

    }
    public static  void inversion(int []arr){
        int n=arr.length;
        if(n==1) return;
        int []a=new int[n/2];
        int []b=new int[n-n/2];
        for(int i=0;i<n/2;i++){
            a[i]=arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i]=arr[n/2+i];
        }
        inversion(a);
        inversion(b);

    }
    public static void main(String[] args) {
        int []arr={8,2,5,3,1,4};
        inversion(arr);
       

    }
}
