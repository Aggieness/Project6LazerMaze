package light;

//I don't feel like finishing this tonight. This is our potential custom data structure, a simple, iterable queue
//that will hold the Segments of each Ray.
//-Will

import java.util.Iterator;

public class CustomQueue<T> implements Iterable<T>{
    private Node<T> head;
    private Node<T> tail;
    private int size;

    @Override
    public Iterator<T> iterator() {
        return new QueueIterator();
    }

    private static class Node<T> {
        private T data;
        private Node<T> next;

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

    public class QueueIterator implements java.util.Iterator<T>{

        private Node<T> currentNode;

        public QueueIterator() {
            currentNode = head;
        }

        @Override
        public boolean hasNext() {
            return currentNode != null;
        }

        @Override
        public T next() {
            T data = currentNode.data;
            currentNode = currentNode.next;
            return data;
        }
    }

    public CustomQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addRear(T element) {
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

    public T getFront(){
        return head.data;
    }

    public boolean contains(T element){
        Node<T> current = head;
        while (current != null){
            if (current.data.equals(element)){
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public int size(){
        return size;
    }

    public T removeFront(){
        T data = head.data;
        head = head.next;
        size--;
        if (isEmpty()){
            tail = null;
        }
        return data;
    }

    public void clear(){
        head = null;
        tail = null;
        size = 0;
    }

    public boolean equals(Object other){
        if (this == other){
            return true;
        }

        if (!(other instanceof CustomQueue<?> otherQueue)){
            return false;
        }

        if (size() != otherQueue.size()){
            return false;
        }

        Node<T> currentThis = this.head;
        Node<?> currentOther = otherQueue.head;
        while (currentThis != null){
            if (!(currentThis.data.equals(currentOther.data))){
                return false;
            }
            currentThis = currentThis.next;
            currentOther = currentOther.next;
        }
        return true;
    }
}
