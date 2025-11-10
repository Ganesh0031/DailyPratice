import java.util.Arrays;

public class CopayArray {
    public static void main(String[] args) {
        int []arr={21,343,343,43,534,544,54,54,5,6};
        System.out.println("This is the orginal copay : "+arr[4]);
        int []brr=arr;
        brr[4]=44;
        System.out.println("This is the shallow copy : "+ arr[4]);
        int []crr= Arrays.copyOf(arr,arr.length);
        System.out.println(arr[6]);
        crr[6]=78;
        System.out.println(arr[6]);

    }
}
