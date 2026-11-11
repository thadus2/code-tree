import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] profit = new int[n];
        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }
        // Please write your code here.
        int[] dp = new int[n + 1];

        dp[0] = 0;

        for (int i = 1; i < n + 1; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] = Math.max(dp[i], dp[i - j - 1] + profit[j]);
            }
        }

        
        System.out.println(dp[n]);
    }
}