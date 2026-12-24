package practise.leetCode;

public class LC55_Jump_Game {
    public static void main(String[] args) {
        int nums[] = {2,3,1,1,4};
        System.out.println(canJump(nums));
    }
    public static boolean canJump(int[] nums) {
//        int goal = nums.length - 1;
//
//        for(int i = nums.length - 2; i >= 0; i--) {
//            if(nums[i] + i >= goal) {
//                goal = i;
//            }
//        }
//        return goal == 0;

        int maxReach = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (i > maxReach) {
                return false;
            }

            maxReach = Math.max(maxReach, i + nums[i]);
            if (maxReach >= n - 1) {
                return true;
            }
        }
        return true;
    }
}
