package ru.geekbrains.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Task3 {
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(reader.readLine());
        int[] a = new int[n];
        StringTokenizer st = new StringTokenizer(reader.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }

        Map<Integer, Long> last = new HashMap<>();
        long total = 0;

        for (int i = 0; i < n; i++) {
            long prev = last.getOrDefault(a[i], 0L);
            long dp = ((total - prev + 1) % MOD + MOD) % MOD; // +MOD для корректного отрицательного остатка
            last.put(a[i], (prev + dp) % MOD);
            total = (total + dp) % MOD;
        }

        System.out.println(total);
        reader.close();
    }
}
