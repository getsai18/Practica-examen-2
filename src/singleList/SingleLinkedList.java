package singleList;
 public class SingleLinkedList {
    private Node head;
    private int size;

    public void add(Job data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
        }
        size++;
    }

    public Job removeLast() {
        if (head == null) return null;

        if (head.next == null) {
            Job data = head.getData();
            head = null;
            size--;
            return data;
        }

        Node current = head;
        while (current.next.next != null) current = current.next;

        Job data = current.next.getData();
        current.next = null;
        size--;
        return data;
    }

    public void addFirst(Job data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void print() {
        if (head == null) {
            System.out.println("[]");
            return;
        }

        Node current = head;
        StringBuilder sb = new StringBuilder("[");
        while (current != null) {
            sb.append(current.getData());
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }
}