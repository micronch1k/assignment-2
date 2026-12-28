public class MyQueue {
    private final MyList data = new MyLinkedList();

    public void enqueue(Student item) { data.addLast(item); }
    public Student dequeue() { return data.removeFirst(); }
    public Student peek() { return data.getFirst(); }
    public int size() { return data.size(); }
    public boolean isEmpty() { return size() == 0; }
}

