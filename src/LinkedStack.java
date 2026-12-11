import java.util.NoSuchElementException;

public class LinkedStack<T> implements SimpleStack<T> {
    private Node<T> top;
    private int count;

    public LinkedStack() {
        top = null;
        count = 0;
    }

    @Override
    public void push(T item) {
        top = new Node<>(item, top);
        count++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        T removedValue = top.value;
        top = top.next;
        count--;
        return removedValue;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return top.value;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    public void clear() {
        top = null;
        count = 0;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<T> current = top;
        while (current != null) {
            result.append(current.value);
            if (current.next != null) {
                result.append(", ");
            }
            current = current.next;
        }
        result.append("]");
        return result.toString();
    }
}
