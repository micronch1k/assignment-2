public class Main {
    static final Student a = new Student(1, "Ali");
    static final Student b = new Student(2, "Dana");
    static final Student c = new Student(3, "Mira");

    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    static void expectBounds(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected invalid index");
        } catch (IndexOutOfBoundsException expected) {
            // Expected for empty structures and invalid positions.
        }
    }

    static void testList(MyList list) {
        expectBounds(list::getFirst);
        expectBounds(() -> list.add(a, 1));
        list.add(b);
        list.addFirst(c);
        list.addLast(a);
        list.add(b, 1);
        check(list.size() == 4 && list.getFirst() == c && list.getLast() == a);
        check(list.indexOf(new Student(2, "Dana")) == 1 && list.lastIndexOf(b) == 2);
        list.set(c, 2);
        check(list.get(2) == c && list.remove(1) == b);
        check(!list.exists(b) && list.lastIndexOf(b) == -1);
        list.sort();
        Student[] copy = list.toArray();
        check(copy.length == 3 && copy[0] == a && copy[1] == c && copy[2] == c);
        copy[0] = b;
        check(list.removeFirst() == a && list.removeLast() == c);
        check(list.removeLast() == c && list.size() == 0);
        for (int i = 0; i < 100; i++) list.add(new Student(i, "Test"));
        int count = 0;
        for (Student s : list) check(s.id() == count++);
        check(count == 100 && list.get(98).id() == 98);
        expectBounds(() -> list.get(-1));
        expectBounds(() -> list.remove(100));
        list.clear();
        check(list.size() == 0 && !list.iterator().hasNext());
        list.add(a);
        check(list.exists(a));
    }

    public static void main(String[] args) {
        testList(new MyArrayList());
        testList(new MyLinkedList());
        MyStack stack = new MyStack();
        MyQueue queue = new MyQueue();
        for (Student s : new Student[]{a, b}) {
            stack.push(s);
            queue.enqueue(s);
        }
        check(stack.size() == 2 && stack.peek() == b && stack.pop() == b);
        check(stack.pop() == a && stack.isEmpty());
        check(queue.size() == 2 && queue.peek() == a && queue.dequeue() == a);
        check(queue.dequeue() == b && queue.isEmpty());
        expectBounds(stack::pop);
        expectBounds(queue::dequeue);
        MyMinHeap heap = new MyMinHeap();
        for (int i = 0; i < 100; i++) heap.insert(new Student(i * 37 % 50, "Test"));
        check(heap.size() == 100 && heap.getMin().id() == 0);
        for (int i = 0; i < 100; i++) check(heap.extractMin().id() == i / 2);
        check(heap.isEmpty());
        expectBounds(heap::extractMin);
        System.out.println("All tests passed");
    }
}

