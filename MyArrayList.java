import java.util.Iterator;

public class MyArrayList implements MyList {
    private Student[] data = new Student[4];
    private int length;

    public int size() { return length; }

    private void check(int i) {
        if (i < 0 || i >= length) throw new IndexOutOfBoundsException(i);
    }

    public Student get(int i) {
        check(i);
        return data[i];
    }

    public void set(Student item, int i) {
        check(i);
        if (item == null) throw new NullPointerException();
        data[i] = item;
    }

    public void add(Student item, int i) {
        if (item == null) throw new NullPointerException();
        if (i < 0 || i > length) throw new IndexOutOfBoundsException(i);
        if (length == data.length) {
            Student[] grown = new Student[length * 2];
            System.arraycopy(data, 0, grown, 0, length);
            data = grown;
        }
        System.arraycopy(data, i, data, i + 1, length - i);
        data[i] = item;
        length++;
    }

    public Student remove(int i) {
        Student old = get(i);
        System.arraycopy(data, i + 1, data, i, length - i - 1);
        data[--length] = null;
        return old;
    }

    public void clear() {
        while (length > 0) data[--length] = null;
    }

    public Iterator<Student> iterator() {
        return new Iterator<>() {
            private int i;
            public boolean hasNext() { return i < length; }
            public Student next() {
                if (!hasNext()) throw new IllegalStateException("Iterator exhausted");
                return data[i++];
            }
        };
    }
}

