package IvnChel.task1_8;

/** Неориентированный граф: дороги хранятся в обычных массивах. */
public class Graph {
    private int[] head; // head[u] - номер первой дороги из перекрёстка u (-1, если дорог нет)
    private int[] to;   // to[i] - куда ведёт дорога номер i
    private int[] next; // next[i] - номер следующей дороги из того же перекрёстка (-1, если последняя)
    private int cnt;    // сколько дорог уже записано

    public Graph(int n, int m) {
        head = new int[n];
        for (int i = 0; i < n; i++) {
            head[i] = -1;
        }
        to = new int[2 * m];   // каждая дорога записывается два раза: туда и обратно
        next = new int[2 * m];
        cnt = 0;
    }

    public void addEdge(int u, int v) {
        add(u, v);
        add(v, u);
    }

    // записать одну дорогу: из u в v
    private void add(int u, int v) {
        to[cnt] = v;
        next[cnt] = head[u];
        head[u] = cnt++;
    }

    // обход в глубину: возвращает галочки для всех перекрёстков, куда можно доехать из start
    public boolean[] reachable(int start) {
        boolean[] seen = new boolean[head.length];
        int[] stack = new int[head.length];
        int sp = 0; // сколько перекрёстков сейчас в стопке

        stack[sp++] = start;
        seen[start] = true;

        while (sp > 0) {
            int u = stack[--sp]; // берём верхний перекрёсток

            int e = head[u];   // первая дорога из u
            while (e != -1) {
                int v = to[e];
                if (!seen[v]) {
                    seen[v] = true;
                    stack[sp++] = v;
                }
                e = next[e];   // следующая дорога из u
            }
        }
        return seen;
    }
}
