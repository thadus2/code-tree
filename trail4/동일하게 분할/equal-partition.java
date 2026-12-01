import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        // Please write your code here.

        int[] dp = new int[100000];
        dp[0] = 1;
        for (int i = 0; i < n; i++) {
            for (int j = sum; j >= 0; j--) {
                int prev = j - arr[i];
                if (prev >= 0 && dp[prev] != 0) {
                    dp[j] = 1;
                }
            }
        }
        
        if (dp[sum / 2] == 0 || sum % 2 == 1) {
            System.out.println("No");
        }
        else {
            System.out.println("Yes");
        }
    }
}