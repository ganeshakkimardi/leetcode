package practise.leetCode;

public class LC62_UniquePaths {
    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 2));
    }
    public static int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (j > 0) {
                    dp[j][i] = dp[j - 1][i] + dp[j][i - 1];
                } else {
                    dp[j][i] = dp[j][i - 1];
                }
            }
        }
        return dp[m-1][n-1];
    }
}
