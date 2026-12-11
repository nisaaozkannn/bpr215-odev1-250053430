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

    private void grow() {
        int newCapacity = elements.length * 2;
        Object[] biggerArray = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            biggerArray[i] = elements[(head + i) % elements.length];
        }
        elements = biggerArray;
        head = 0;
        tail = size;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        @SuppressWarnings("unchecked")
        T removedItem = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return removedItem;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        @SuppressWarnings("unchecked")
        T frontItem = (T) elements[head];
        return frontItem;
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

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            int index = (head + i) % elements.length;
            result.append(elements[index]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        result.append("]");
        return result.toString();
    }
}
