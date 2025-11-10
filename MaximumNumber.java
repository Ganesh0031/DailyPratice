public class MaximumNumber {
    public static void main(String[] args) {
        int []arr={49,45,43,36,65,75,32,44,5};
        for(int i=0;i<arr.length;i++){
            if(arr[i]<35) {
                System.out.println(i);
                break;
            }
        }
    }
}
