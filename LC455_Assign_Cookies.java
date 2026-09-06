package practise.leetCode;

import java.util.Arrays;

public class LC455_Assign_Cookies {
    public static void main(String[] args) {
        int g[] = {1,2,3}, s[] = {1,1};
        System.out.println(findContentChildren(g, s));

    }
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int children = 0, cookie = 0;

        while(children < g.length && cookie < s.length) {
            if(g[children] <= s[cookie]) {
                children++;
            }
            cookie++;
        }
        return children;
    }
}
