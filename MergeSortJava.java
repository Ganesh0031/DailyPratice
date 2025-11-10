import java.util.Arrays;

public class MergeSortJava {
    public static void sorting(int []a,int []b,int []ans){
        int k=0, i=0,j=0,m=a.length-1,n=b.length-1;
        while(i<m && j<n){
            if(a[i]<=b[j]) ans[k++] =a[i++];
            else ans[k++]=b[j++];

        }
        if(i==m){
            while(j<=n){
                ans[k++]=b[j++];
            }
        }
        if(j==n){
            while(i<=m){
                ans[k++]=a[i++];
            }
        }
    }
    public static void main(String[] args) {
        int []a={3,54,2,3,2,34};
        int []b={1,2,3,4,5,6};
        Arrays.sort(a);
        Arrays.sort(b);
        int []ans=new int[a.length+b.length];
        sorting(a,b,ans);
        for(int ele:ans){
            System.out.print(ele+" ");
        }
    }
}
