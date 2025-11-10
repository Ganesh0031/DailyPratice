public class FirstStepSorting {
    public  static  void print(int []arr){
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
    public static void main(String[] args) {
        int []arr={5,4,3,2,1};
        int n=arr.length;
        print(arr);
        boolean flage=false;
        for(int k=1;k<n;k++) {
            for (int i = 0; i < n - k; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }

            }
        }
        System.out.println();
        print(arr);

    }
}
