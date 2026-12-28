public interface MyList extends Iterable<Student> {
    void set(Student item, int index);
    void add(Student item, int index);
    Student get(int index);
    Student remove(int index);
    int size();
    void clear();

    default void add(Student item) { add(item, size()); }
    default void addFirst(Student item) { add(item, 0); }
    default void addLast(Student item) { add(item); }
    default Student getFirst() { return get(0); }
    default Student getLast() { return get(size() - 1); }
    default Student removeFirst() { return remove(0); }
    default Student removeLast() { return remove(size() - 1); }

    default int indexOf(Student item) {
        int i = 0;
        for (Student s : this) {
            if (s.equals(item)) return i;
            i++;
        }
        return -1;
    }

    default int lastIndexOf(Student item) {
        int i = 0, found = -1;
        for (Student s : this) {
            if (s.equals(item)) found = i;
            i++;
        }
        return found;
    }

    default boolean exists(Student item) { return indexOf(item) >= 0; }

    default Student[] toArray() {
        Student[] copy = new Student[size()];
        int i = 0;
        for (Student s : this) copy[i++] = s;
        return copy;
    }

    // Stable insertion sort on a snapshot avoids repeated linked-list lookups.
    default void sort() {
        Student[] a = toArray();
        for (int i = 1; i < a.length; i++) {
            Student value = a[i];
            int j = i;
            while (j > 0 && a[j - 1].compareTo(value) > 0) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
        clear();
        for (Student s : a) add(s);
    }
}

