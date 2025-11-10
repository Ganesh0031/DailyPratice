import java.util.ArrayList;

public class knearest {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int n=arr.length;
        int k=3;
        int x=3;
        int lo=0;
        int hi=n-1;
        int val=-1; 
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(arr[mid]==k){
                val=mid;
                break;
            }
            else if(arr[mid]>k){
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        ArrayList<Integer>ans=new ArrayList<>();
        ans.add(arr[val]);
        int q=val-1; int w=val+1;
        int i=1;
        while(q>0 || w<n){
            if(i==x){
                break;
            }
            int pos=val-q;
            int pos2=w-val;

            if(pos<=pos2){
                ans.add(arr[q]);
                q--;
                i++;
            }
            else{
                ans.add(arr[w]);
                w++;
                i++;
            }
        }
        for(int j=0;j<ans.size();j++){
            System.out.println(ans.get(j)+" ");
        }
    }
}
