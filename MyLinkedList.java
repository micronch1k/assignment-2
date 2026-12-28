import java.util.Iterator;

public class MyLinkedList implements MyList {
    private class MyNode {
        Student item;
        MyNode prev, next;
        MyNode(Student item) { this.item = item; }
    }

    private MyNode head, tail;
    private int size;

    public int size() { return size; }

    private MyNode node(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException(i);
        if (i < size / 2) {
            MyNode p = head;
            for (int j = 0; j < i; j++) p = p.next;
            return p;
        }
        MyNode p = tail;
        for (int j = size - 1; j > i; j--) p = p.prev;
        return p;
    }

    public Student get(int i) { return node(i).item; }

    public void set(Student item, int i) {
        if (item == null) throw new NullPointerException();
        node(i).item = item;
    }

    public void add(Student item, int i) {
        if (item == null) throw new NullPointerException();
        MyNode p = new MyNode(item);
        p.next = i == size ? null : node(i);
        p.prev = p.next == null ? tail : p.next.prev;
        if (p.prev == null) head = p;
        else p.prev.next = p;
        if (p.next == null) tail = p;
        else p.next.prev = p;
        size++;
    }

    public Student remove(int i) {
        MyNode p = node(i);
        if (p.prev == null) head = p.next;
        else p.prev.next = p.next;
        if (p.next == null) tail = p.prev;
        else p.next.prev = p.prev;
        size--;
        return p.item;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    public Iterator<Student> iterator() {
        return new Iterator<>() {
            private MyNode current = head;
            public boolean hasNext() { return current != null; }
            public Student next() {
                if (!hasNext()) throw new IllegalStateException("Iterator exhausted");
                Student value = current.item;
                current = current.next;
                return value;
            }
        };
    }
}

