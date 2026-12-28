public record Student(int id, String name) implements Comparable<Student> {
    public int compareTo(Student other) {
        return Integer.compare(id, other.id);
    }
}

