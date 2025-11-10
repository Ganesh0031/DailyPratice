package StackI;

public class SpanDay {
    public static void main(String[] args) {
        int[] arr = {10, 4, 5, 90, 120, 80};
        int n = arr.length;
        int[] ans = new int[n];
        ans[0] = 1;
        for (int i = 1; i < n; i++) {
            ans[i] = 1;
            for (int j = i - 1; j >= 0 && (arr[i] > arr[j]); j--) {
                ans[i]++;
            }
        }
        for (int ele : ans) {
            System.out.println(ele);
        }
    }
}
