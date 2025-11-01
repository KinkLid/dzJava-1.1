import java.util.Collection;
import java.util.Arrays;

public class MyArrayList<E> {
    private Object[] elements;
    private int size;

    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
    }

    public MyArrayList(int initialCapacity) {
        if (initialCapacity < 0) throw new IllegalArgumentException("capacity < 0");
        this.elements = new Object[Math.max(initialCapacity, DEFAULT_CAPACITY)];
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void add(E e) {
        validateCapacity(size + 1);
        elements[size++] = e;
    }

    public E get(int index) {
        rangeCheck(index);
        @SuppressWarnings("unchecked")
        E value = (E) elements[index];
        return value;
    }

    public E remove(int index) {
        rangeCheck(index);
        @SuppressWarnings("unchecked")
        E old = (E) elements[index];
        final int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null;
        return old;
    }

    public void addAll(Collection<? extends E> c) {
        if (c == null) throw new NullPointerException("c == null");
        Object[] src = c.toArray();
        final int numNew = src.length;
        validateCapacity(size + numNew);
        System.arraycopy(src, 0, elements, size, numNew);
        size += numNew;
    }

    public void addAll(MyArrayList<? extends E> other) {
        if (other == null) throw new NullPointerException("other == null");
        final int otherSize = other.size;
        validateCapacity(size + other.size);
        System.arraycopy(other.elements, 0, elements, size, otherSize);
        size += otherSize;
    }

    private void validateCapacity(int minCapacity) {
        if (minCapacity <= elements.length) return;
        int newCapacity = elements.length * 2;
        if (newCapacity < minCapacity) newCapacity = minCapacity;
        elements = Arrays.copyOf(elements, newCapacity);
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
    }

    @Override public String toString() {
        Object[] visible = Arrays.copyOf(elements, size);
        return Arrays.toString(visible);
    }

    public static void main(String[] args) {
        MyArrayList<String> a = new MyArrayList<>();
        a.add("A");
        a.add("B");
        a.addAll(Arrays.asList("C", "D", "E"));
        System.out.println(a.get(2)); // C
        System.out.println(a.remove(1)); // B
        System.out.println(a); // [A, C, D, E]

        MyArrayList<String> b = new MyArrayList<>();
        b.add("X");
        b.add("Y");
        a.addAll(b);
        System.out.println(a); // [A, C, D, E, X, Y]
    }
}
