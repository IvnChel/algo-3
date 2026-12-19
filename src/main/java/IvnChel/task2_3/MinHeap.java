package IvnChel.task2_3;

/** Куча (очередь с приоритетом): наверху всегда пара с наименьшим расстоянием. */
public class MinHeap {
    private int[] vert; // vert[i] - номер вершины в ячейке i
    private long[] key; // key[i] - расстояние до неё
    private int size;   // сколько пар сейчас в куче

    public MinHeap(int capacity) {
        vert = new int[capacity];
        key = new long[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // добавить пару (v, d): кладём в конец и поднимаем вверх, пока родитель больше
    public void push(int v, long d) {
        int i = size++;
        while (i > 0 && key[(i - 1) / 2] > d) {
            int p = (i - 1) / 2; // родитель
            vert[i] = vert[p];
            key[i] = key[p];
            i = p;
        }
        vert[i] = v;
        key[i] = d;
    }

    public int topVertex() {
        return vert[0];
    }

    public long topKey() {
        return key[0];
    }

    // убрать верхнюю пару: на её место ставим последнюю и опускаем вниз
    public void pop() {
        size--;
        if (size == 0) {
            return;
        }
        int v = vert[size];
        long d = key[size];
        int i = 0;
        while (2 * i + 1 < size) {
            int c = 2 * i + 1; // левый ребёнок
            if (c + 1 < size && key[c + 1] < key[c]) {
                c++;           // правый меньше, берём его
            }
            if (key[c] >= d) {
                break;
            }
            vert[i] = vert[c];
            key[i] = key[c];
            i = c;
        }
        vert[i] = v;
        key[i] = d;
    }
}
