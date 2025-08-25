package ru.geekbrains.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Task4 {
    public static class Tank{
        long l,r,a;

        public Tank(long l, long r, long a) {
            this.l = l;
            this.r = r;
            this.a = a;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        Tank[] tanks = new Tank[n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            long l = Long.parseLong(st.nextToken());
            long r = Long.parseLong(st.nextToken());
            long a = Long.parseLong(st.nextToken());
            tanks[i] = new Tank(l,r,a);
        }
        long[] left = new long[n];
        long[] right = new long[n];

        long flow = 0;

        for (int i = 1; i < n; i++) {
            flow = Math.min(tanks[i].l, tanks[i-1].a + left[i-1]);
            left[i] = Math.min(flow, tanks[i-1].a + left[i-1]);
        }

        for (int i = n-2; i >= 0; i--) {
            flow = Math.min(tanks[i].r, tanks[i+1].a + right[i+1]);
            right[i] = Math.min(flow, tanks[i+1].a + right[i+1]);
        }

        long answer = 0;
        for (int i = 0; i < n; i++) {
            long total = tanks[i].a + left[i] + right[i];
            answer = Math.max(answer, total);
        }
        System.out.println(answer);
        reader.close();
    }
}
