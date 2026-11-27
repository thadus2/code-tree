import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] exp = new int[n];
        int[] time = new int[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            exp[i] = sc.nextInt();
            time[i] = sc.nextInt();
            max = Math.max(max, exp[i]);
        }
        // Please write your code here.
        int[] dp = new int[m + max + 1];
        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            for (int j = m + max; j >= 0; j--) {
                int curr = j - exp[i];
                if (curr >= 0 && dp[curr] != 0) {
                    if (dp[j] == 0) {
                        dp[j] = dp[curr] + time[i];
                    } else {
                        dp[j] = Math.min(dp[curr] + time[i], dp[j]);
                    }
                }
            }
        }
        int min = 100000000;
        for (int i = m; i <= m + max; i++) {
            if (dp[i] != 0) min = Math.min(min, dp[i]);
        }
        if (min == 100000000) {
            System.out.println(-1);
        } else {
            System.out.println(min - 1);
        }
    }
}