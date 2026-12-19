package practise.leetCode;

public class LC213_House_Robber_II {
    public static void main(String[] args) {
        int nums[] = {1,2,3,1};
        System.out.println(rob(nums));
    }
    public static int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        int n = nums.length;
        return Math.max(getMax(nums, 0, n - 2), getMax(nums, 1, n - 1));
    }
    private static int getMax(int[] nums, int start, int end) {
        int prev = 0, maxRob = 0;
        for (int i = start; i <= end; i++) {
            int temp = Math.max(maxRob, nums[i] + prev);
            prev = maxRob;
            maxRob = temp;
        }
        return maxRob;
    }
}
