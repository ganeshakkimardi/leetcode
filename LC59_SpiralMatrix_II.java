package practise.leetCode;

import java.util.Arrays;

public class LC59_SpiralMatrix_II {
    public static void main(String[] args) {
        int n = 3;
        int[][] matrix = new int[n][n];
        matrix = generateMatrix(n);

        for (int i = 0; i < n; i++) {
            System.out.print(Arrays.toString(matrix[i]));

            if (i < n - 1) {
                System.out.print(",");
            }
        }
        System.out.println("]");
    }
    public static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];

        if (n == 0) {
            return matrix;
        }

        int rowStart = 0;
        int rowEnd = n-1;
        int colStart = 0;
        int colEnd = n-1;
        int num = 1;

        while (rowStart <= rowEnd && colStart <= colEnd) {
            for (int i = colStart; i <= colEnd; i++) {
                matrix[rowStart][i] = num++;
            }
            rowStart++;

            for (int i = rowStart; i <= rowEnd; i++) {
                matrix[i][colEnd] = num++;
            }
            colEnd--;

            for (int i = colEnd; i >= colStart; i--) {
                if (rowStart <= rowEnd)
                    matrix[rowEnd][i] = num++;
            }
            rowEnd--;

            for (int i = rowEnd; i >= rowStart; i--) {
                if (colStart <= colEnd)
                    matrix[i][colStart] = num++;
            }
            colStart++;
        }
        return matrix;
    }
}
