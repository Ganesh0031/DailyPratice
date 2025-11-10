public class Threshold {
    public static void main(String[] args) {
        int[] arr = {5, 1, 9, 2};
        int threshold = 6;
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        int lo=1 ,hi=max;
        while(lo<=hi){
            int temp=lo+(hi-lo)/2;

        }
        double val=2/9f;

        System.out.println(val);
    }
}
