package stack;

 
 public class ArrayStack<T> implements Stack<T> {
    private Object[] data;
    private int top;

    public ArrayStack() {
        this(10);
    }

    public ArrayStack(int inicializacion) {
        data = new Object[inicializacion];
        top = 0;
    }

    @Override
    public void push(T data) {
        if (top == this.data.length) extender();
        this.data[top++] = data;
    }

    @Override
    public T pop() {
        if (isEmpty()) return null;
        T value = (T) data[--top];
        data[top] = null;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) return null;
        return (T) data[top - 1];
    }

    @Override
    public void clear() {
        data = new Object[data.length];
        top = 0;
    }

    @Override
    public void print() {
        if (isEmpty()) {
            System.out.println("[]");
            return;
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < top; i++) {
            sb.append(data[i]);
            if (i != top - 1) sb.append(" -> ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }

    private void extender() {
        Object[] newData = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) newData[i] = data[i];
        data = newData;
    }
}