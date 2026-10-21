package practise.leetCode;

import java.util.HashSet;

public class LC217_ContainsDuplicate {
    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1,2,3,4}));
    }
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int n : nums) {
            if(set.contains(n))
                return true;
            else
                set.add(n);
        }
        return false;
    }
}
