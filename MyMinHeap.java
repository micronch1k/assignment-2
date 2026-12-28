public class MyMinHeap {
    private final MyArrayList data = new MyArrayList();

    public int size() { return data.size(); }
    public boolean isEmpty() { return size() == 0; }
    public Student getMin() { return data.getFirst(); }

    private boolean less(int i, int j) {
        return data.get(i).compareTo(data.get(j)) < 0;
    }

    private void swap(int i, int j) {
        Student tmp = data.get(i);
        data.set(data.get(j), i);
        data.set(tmp, j);
    }

    public void insert(Student item) {
        data.add(item);
        int i = size() - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (!less(i, parent)) break;
            swap(i, parent);
            i = parent;
        }
    }

    public Student extractMin() {
        Student min = getMin();
        Student last = data.removeLast();
        if (isEmpty()) return min;
        data.set(last, 0);
        int i = 0;
        while (i < size() / 2) {
            int child = 2 * i + 1;
            if (child + 1 < size() && less(child + 1, child)) child++;
            if (!less(child, i)) break;
            swap(i, child);
            i = child;
        }
        return min;
    }
}

