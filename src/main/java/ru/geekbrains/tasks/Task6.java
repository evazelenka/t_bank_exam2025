package ru.geekbrains.tasks;

import java.io.*;
import java.util.*;

public class Task6 {
    static class Edge {
        int to, id;
        Edge(int to, int id) {
            this.to = to;
            this.id = id;
        }
    }

    static List<Edge>[] g;
    static boolean[] used;
    static int[] from, to;
    static boolean[] oriented;
    static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        g = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) g[i] = new ArrayList<>();
        from = new int[m];
        to = new int[m];
        oriented = new boolean[m];
        used = new boolean[n + 1];

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            from[i] = u;
            to[i] = v;
            g[u].add(new Edge(v, i));
            g[v].add(new Edge(u, i));
        }

        int rootParity = dfs(1);
        if (rootParity != 0) {
            System.out.println(-1);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m; i++) {
            sb.append(from[i]).append(" ").append(to[i]).append("\n");
        }
        System.out.print(sb);
    }

    // Возвращает 1, если вершина v имеет нечётное число исходящих рёбер в поддереве
    static int dfs(int v) {
        used[v] = true;
        int parity = 0;
        for (Edge e : g[v]) {
            if (oriented[e.id]) continue;
            int u = e.to;
            oriented[e.id] = true;
            if (!used[u]) {
                int childParity = dfs(u);
                if (childParity == 0) {
                    // ориентируем ребро v -> u
                    from[e.id] = v;
                    to[e.id] = u;
                } else {
                    // ориентируем ребро u -> v
                    from[e.id] = u;
                    to[e.id] = v;
                    parity ^= 1;
                }
            } else {
                // ребро к уже посещённой вершине, можно ориентировать произвольно
                from[e.id] = v;
                to[e.id] = u;
                // не меняем parity
            }
        }
        return parity;
    }
}
