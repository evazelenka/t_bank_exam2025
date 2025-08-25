package ru.geekbrains.tasks;

import java.io.*;
import java.util.*;

public class Task5 {
    static final int MOD = 1_000_000_007;
    static long[][] C; // биномиальные коэффициенты

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // Предвычислим биномиальные коэффициенты
        C = new long[n + k + 1][k + 1];
        for (int i = 0; i <= n + k; i++) {
            C[i][0] = 1;
            for (int j = 1; j <= Math.min(i, k); j++) {
                C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD;
            }
        }

        long[][] dp = new long[n + 1][n + 1];
        dp[0][0] = 1;

        for (int x = 1; x <= n; x++) {
            for (int s = 0; s <= n; s++) {
                if (dp[s][x - 1] == 0) continue;
                for (int cnt = 0; s + cnt * x <= n; cnt++) {
                    long ways = C[cnt + k - 1][k - 1];
                    dp[s + cnt * x][x] = (dp[s + cnt * x][x] + dp[s][x - 1] * ways) % MOD;
                }
            }
        }

        System.out.println(dp[n][n]);
    }
}