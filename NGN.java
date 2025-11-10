import java.util.Stack;

public class NGN {
    public static void main(String[] args) {
        int []arr={1,3,2,1,8,6,3,4};
        Stack<Integer>st=new Stack<>();
        int n=arr.length;
        st.push(arr[n-1]);
        arr[n-1]=-1;
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println(st);
        System.out.println();
        int j=n-2;
        while(j>=0){
            while(!st.isEmpty() && st.peek()<arr[j]  ){
                st.pop();
            }
            int temp = arr[j];
            if(st.isEmpty()){
                arr[j] = -1;
            } else {
                arr[j] = st.peek();
            }

            st.push(temp);
            j--;

        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
