public class MyStack {
    private final MyList data = new MyArrayList();

    public void push(Student item) { data.addLast(item); }
    public Student pop() { return data.removeLast(); }
    public Student peek() { return data.getLast(); }
    public int size() { return data.size(); }
    public boolean isEmpty() { return size() == 0; }
}

