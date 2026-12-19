package IvnChel.task3_2;

/** Группы деревень: можно узнать, в какой группе деревня, и слить две группы в одну. */
public class DisjointSet {
    private int[] parent; // parent[x] - "начальник" деревни x (у главы группы - он сам)
    private int[] size;   // size[x] - сколько деревень в группе, если x - её глава

    public DisjointSet(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i; // сначала каждая деревня - сама себе группа
            size[i] = 1;
        }
    }

    // найти главу группы, в которой лежит x
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // по пути подвешиваем деревню сразу к главе
        }
        return parent[x];
    }

    // слить группы деревень a и b; false, если они уже в одной группе
    public boolean union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) {
            return false;
        }
        if (size[a] < size[b]) { // a делаем большей группой
            int temp = a;
            a = b;
            b = temp;
        }
        parent[b] = a;          // меньшую группу подвешиваем к большей
        size[a] += size[b];
        return true;
    }
}
