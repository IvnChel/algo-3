package IvnChel.task3_2;

/** Дорога между деревнями a и b стоимостью w. Дороги сортируются по стоимости. */
public class Edge implements Comparable<Edge> {
    public int a;
    public int b;
    public int w;

    public Edge(int a, int b, int w) {
        this.a = a;
        this.b = b;
        this.w = w;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(w, other.w);
    }
}
