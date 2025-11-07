package queue;
 public class ArrayQueue<T> implements Queue<T> {
    private Object[] data;
    private int rear;
    private int front;
    private int size;

    public ArrayQueue() {
        this(10);
    }

    public ArrayQueue(int inicializacion) {
        data = new Object[inicializacion];
        rear = 0;
        front = 0;
        size = 0;
    }

    @Override
    public void offer(T data) {
        if (this.data.length == size) {
            extender();
        }

        this.data[rear] = data;
        rear = (rear + 1) % this.data.length;
        size++;
    }

    @Override
    public T poll() {
        if (isEmpty()) return null;

        T valor = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        size--;
        return valor;
    }

    @Override
    public T peek() {
        if (isEmpty()) return null;
        return (T) data[front];
    }

    @Override
    public void clear() {
        data = new Object[data.length];
        size = 0;
        front = 0;
        rear = 0;
    }

    @Override
    public void print() {
        if (isEmpty()) {
            System.out.println("[]");
            return;
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[(front + i) % data.length]);
            if (i != size - 1) sb.append(" -> ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    private void extender() {
        Object[] newData = new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            newData[i] = data[(front + i) % data.length];
        }
        data = newData;
        front = 0;
        rear = size;
    }
}