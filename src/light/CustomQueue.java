package light;

//I don't feel like finishing this tonight. This is our potential custom data structure, a simple, iterable queue
//that will hold the Segments of each Ray.
//-Will

public class CustomQueue<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    private class Node<T> {
        public T data;
        public Node<T> next;

        public Node(T inData) {
            data = inData;
            next = null;
        }
        public Node(T inData, Node<T> inNext) {
            data = inData;
            next = inNext;
        }
        public boolean hasNext() {
            return next != null;
        }
    }

    public CustomQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    public void add(T element) {
        if(element == null) {
            throw new IllegalArgumentException("null input!");
        }
        if(head == null) {
            tail = new Node<>(element);
            head = tail;
        } else {
            tail.next = new Node<>(element);
            tail = tail.next;
        }
        size++;
    }
}
