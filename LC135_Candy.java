package practise.leetCode;

public class LC135_Candy {
    public static void main(String[] args) {
        int ratings[] = {1,0,2};
        System.out.println(candy(ratings));
    }
    public static int candy(int[] ratings) {
        int n = ratings.length;
        int candies[] = new int[n];
        int out = 0;

        for (int i = 0; i < n; i++) {
            candies[i] = i;
        }

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        for (int i = 0; i < n; i++) {
            out += candies[i];
        }

        return out;
    }
}
