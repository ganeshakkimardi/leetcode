package practise.leetCode;

import java.lang.reflect.Array;
import java.util.Arrays;

public class LC1833_MaximumIceCreamBars {
    public static void main(String[] args) {
        int costs[] = {1,3,2,4,1};
        int coins = 7;
        System.out.println(maxIceCream(costs, coins));
    }
    public static int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int out = 0;

        for(int i = 0; i < costs.length; i++) {
            if (costs[i] > coins) break;
            coins-=costs[i];
            out++;
        }
        return out;
    }
}
