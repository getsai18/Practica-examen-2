package singleList;
 public class Node {
    Job data;
    Node next;

    public Node(Job data) {
        this.data = data;
        this.next = null;
    }

    public Job getData() {
        return data;
    }
}