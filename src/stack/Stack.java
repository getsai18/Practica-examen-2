package stack;
 public interface Stack<T> {
    void push(T data);
    T pop();
    T peek();
    void clear();
    void print();
    boolean isEmpty();
    int size();
}