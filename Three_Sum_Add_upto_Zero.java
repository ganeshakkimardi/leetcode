package practise.leetCode;

import java.util.Arrays;

public class Three_Sum_Add_upto_Zero {
    public static void main(String[] args) {
        int arr[] = {-1, 0, 1, 2, -1, -4};
        int i = 0, j = 0, k = arr.length - 1;
        Arrays.sort(arr);

        for(i = 0; i < k - 1; i++) {
            j = i + 1;
            k = arr.length - 1;
            int sum = arr[i] + arr[j] + arr[k];
            while (j < k) {
                if (sum == 0) {
                    System.out.println(Arrays.asList(arr[i], arr[j], arr[k]));
                    j++;k--;
                } else if(sum > 0)
                    k--;
                else if (sum < 0)
                    j++;
            }
        }
    }
}
