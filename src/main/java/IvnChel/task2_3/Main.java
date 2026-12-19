package IvnChel.task2_3;

import java.util.Scanner;

/** Задача 2.3. Энергия робота: алгоритм Дейкстры (кратчайший путь из s в t). */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // вершин
        int m = sc.nextInt(); // дорог
        int s = sc.nextInt(); // откуда
        int t = sc.nextInt(); // куда

        // дороги ориентированные: из u в v, храним так же, как в задаче 1.8
        int[] head = new int[n];
        for (int i = 0; i < n; i++) {
            head[i] = -1;
        }
        int[] next = new int[m];
        int[] to = new int[m];
        long[] w = new long[m]; // w[i] - сколько энергии стоит дорога i
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            to[i] = v;
            w[i] = sc.nextLong();
            next[i] = head[u];
            head[u] = i;
        }

        // dist[v] - лучшая известная цена пути до v (сначала "бесконечность")
        long[] dist = new long[n];
        for (int i = 0; i < n; i++) {
            dist[i] = Long.MAX_VALUE;
        }
        dist[s] = 0;

        MinHeap heap = new MinHeap(m + 1); // в куче будет не больше m + 1 записей
        heap.push(s, 0);

        while (!heap.isEmpty()) {
            int u = heap.topVertex();
            long d = heap.topKey();
            heap.pop();

            if (d > dist[u]) {
                continue; // запись устарела, путь до u уже нашли короче
            }
            if (u == t) {
                break;    // до t дошли, дальше искать не нужно
            }

            int e = head[u];
            while (e != -1) {
                long newDist = d + w[e];
                if (newDist < dist[to[e]]) {
                    dist[to[e]] = newDist;
                    heap.push(to[e], newDist);
                }
                e = next[e];
            }
        }

        if (dist[t] == Long.MAX_VALUE) {
            System.out.println("UNREACHABLE");
        } else {
            System.out.println("cost=" + dist[t]);
        }
    }
}
