package practise.leetCode;

import java.util.Arrays;

public class LC41_FirstMissingPositive {
    public static void main(String[] args) {
        int nums[] = {3,4,-1,1};
        System.out.println(firstMissingPositive(nums));
    }

    private static int firstMissingPositive(int[] nums) {
        int filteredNums[] = Arrays.stream(nums).filter(n -> n > 0).toArray();
        int target = 1;
        Arrays.sort(filteredNums);

        for (int n : filteredNums) {
            if (n == target) {
                target++;
            } else if (n > target) {
                return target;
            }
        }
        return target;
    }
}
