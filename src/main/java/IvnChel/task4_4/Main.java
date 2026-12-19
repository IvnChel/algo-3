package IvnChel.task4_4;

import java.util.Scanner;

/**
 * Задача 4.4. Установка пакетов: топологическая сортировка (алгоритм Кана).
 * Если есть цикл, выводим CYCLE и пакеты, которые в него входят.
 * Пара "a b" значит: пакет b зависит от a, поэтому a ставится раньше.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // пакетов
        int m = sc.nextInt(); // зависимостей

        // зависимости ориентированные: из a в b, храним так же, как в задаче 1.8
        int[] head = new int[n];
        for (int i = 0; i < n; i++) {
            head[i] = -1;
        }
        int[] next = new int[m];
        int[] to = new int[m];
        int[] indeg = new int[n]; // indeg[v] - сколько пакетов надо поставить до v
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            to[i] = b;
            next[i] = head[a];
            head[a] = i;
            indeg[b]++;
        }

        // order - очередь и одновременно готовый порядок установки
        int[] order = new int[n];
        int qh = 0; // откуда берём из очереди
        int qt = 0; // куда кладём в очередь

        for (int v = 0; v < n; v++) {
            if (indeg[v] == 0) {
                order[qt++] = v; // эти пакеты ничего не ждут, ставим сразу
            }
        }
        while (qh < qt) {
            int u = order[qh++]; // ставим пакет u
            int e = head[u];
            while (e != -1) {
                indeg[to[e]]--;           // для зависящего пакета одно ожидание закончилось
                if (indeg[to[e]] == 0) {
                    order[qt++] = to[e];  // больше ничего не ждёт
                }
                e = next[e];
            }
        }

        if (qt == n) {
            // поставили все пакеты
            String line = "";
            for (int i = 0; i < n; i++) {
                line = line + order[i] + " ";
            }
            System.out.println(line.trim());
        } else {
            // остались пакеты, которые ждут друг друга: среди них есть цикл
            System.out.println("CYCLE");

            // pred[v] - какой из оставшихся пакетов стоит перед v
            int[] pred = new int[n];
            for (int i = 0; i < n; i++) {
                pred[i] = -1;
            }
            for (int u = 0; u < n; u++) {
                if (indeg[u] == 0) {
                    continue; // пакет u уже поставлен
                }
                int e = head[u];
                while (e != -1) {
                    if (indeg[to[e]] > 0) {
                        pred[to[e]] = u;
                    }
                    e = next[e];
                }
            }

            // берём любой оставшийся пакет и идём назад, пока не попадём в уже виденный: он на цикле
            int v = 0;
            while (indeg[v] == 0) {
                v++;
            }
            boolean[] seen = new boolean[n];
            while (!seen[v]) {
                seen[v] = true;
                v = pred[v];
            }

            // собираем цикл, двигаясь назад от v
            int[] cycle = new int[n];
            int len = 0;
            cycle[len++] = v;
            int c = pred[v];
            while (c != v) {
                cycle[len++] = c;
                c = pred[c];
            }

            // выводим в обратном порядке, чтобы зависимости шли слева направо
            String line = "";
            for (int i = len - 1; i >= 0; i--) {
                line = line + cycle[i] + " ";
            }
            System.out.println(line.trim());
        }
    }
}
