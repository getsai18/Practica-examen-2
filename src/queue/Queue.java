package queue;

 public interface Queue<T> {
    void offer(T data);
    T poll();
    T peek();
    void clear();
    void print();
    int size();
    boolean isEmpty();
}