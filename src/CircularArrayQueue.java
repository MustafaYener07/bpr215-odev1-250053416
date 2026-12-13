import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        elements = new Object[4];
        head = 0;
        tail = 0;
        size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            grow();
        }
        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş, eleman çıkarılamaz.");
        }
        T removedItem = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return removedItem;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş.");
        }
        return (T) elements[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    private void grow() {
        Object[] resizedElements = new Object[elements.length * 2];
        for (int offset = 0; offset < size; offset++) {
            int sourceIndex = (head + offset) % elements.length;
            resizedElements[offset] = elements[sourceIndex];
        }
        elements = resizedElements;
        head = 0;
        tail = size;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder result = new StringBuilder("[");
        for (int offset = 0; offset < size; offset++) {
            int currentIndex = (head + offset) % elements.length;
            result.append(elements[currentIndex]);
            if (offset < size - 1) {
                result.append(", ");
            }
        }
        result.append("]");
        return result.toString();
    }
}
