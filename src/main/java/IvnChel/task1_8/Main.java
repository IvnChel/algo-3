package IvnChel.task1_8;

import java.util.Scanner;

/** Задача 1.8. Перекрёстки города: для каждого старта выводим, куда можно доехать. */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // перекрёстков
        int m = sc.nextInt(); // дорог
        Graph g = new Graph(n, m);
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            g.addEdge(u, v);
        }

        int k = sc.nextInt(); // вопросов
        for (int i = 0; i < k; i++) {
            int start = sc.nextInt();
            boolean[] seen = g.reachable(start);

            String line = "";
            for (int v = 0; v < n; v++) {
                if (seen[v]) {
                    line = line + v + " ";
                }
            }
            System.out.println(line.trim());
        }
    }
}
