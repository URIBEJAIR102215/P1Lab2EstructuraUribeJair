package modelUribe;

public class StackListUribe<T> {
    private StackNodeUribe<T> top;

    public StackListUribe() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(T value) {
        StackNodeUribe<T> newNode = new StackNodeUribe<>(value);
        newNode.next = top;
        top = newNode;
    }

    public T pop() {
        if (isEmpty()) return null;
        T value = top.data;
        top = top.next;
        return value;
    }

    public T peek() {
        if (isEmpty()) return null;
        return top.data;
    }
}
