package IvnChel.task3_2;

import java.util.Arrays;
import java.util.Scanner;

/** Задача 3.2. Дороги между деревнями: алгоритм Краскала (минимальное остовное дерево). */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // деревень
        int m = sc.nextInt(); // возможных дорог
        Edge[] edges = new Edge[m];
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int w = sc.nextInt();
            edges[i] = new Edge(a, b, w);
        }

        Arrays.sort(edges); // от дешёвых дорог к дорогим

        DisjointSet groups = new DisjointSet(n);
        long total = 0; // сколько денег потратим
        int used = 0;   // сколько дорог построили

        for (int i = 0; i < m; i++) {
            Edge e = edges[i];
            if (groups.union(e.a, e.b)) { // деревни ещё не связаны - строим дорогу
                total += e.w;
                used++;
            }
        }

        if (n <= 1 || used == n - 1) {
            System.out.println(total);
        } else {
            System.out.println("IMPOSSIBLE"); // деревни не удалось соединить все вместе
        }
    }
}
