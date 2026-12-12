package light;

//I don't feel like finishing this tonight. This is our potential custom data structure, a simple, iterable queue
//that will hold the Segments of each Ray.
//-Will
// I think this class is finished - Ben
// this should also be able to get last, I think. Because the last item added will be in the
// 'front of the train', so to speak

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

        /**
         * makes a new node with data inData
         *
         * @param inData data which the node holds on to
         */
        public Node(T inData) {
            data = inData;
            next = null;
        }

        /**
         *
         * @return true if the node has a next, otherwise false
         */
        public boolean hasNext() {
            return next != null;
        }
    }

    public class QueueIterator implements java.util.Iterator<T>{

        private Node<T> currentNode;

        /**
         * makes a new queue iterator
         */
        public QueueIterator() {
            currentNode = head;
        }

        /**
         *
         * @return true if the iterator has a next
         */
        @Override
        public boolean hasNext() {
            return currentNode != null;
        }

        /**
         *
         * @return the next value
         */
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

    /**
     *
     * @param element item to be added to the back of queue
     */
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

    /**
     *
     * @return the element at the front of the queue
     */
    public T getFront(){
        return head.data;
    }

    /**
     *
     * @return the element at the end of the queue
     */
    public T getRear(){
        return tail.data;
    }

    /**
     *
     * @param element thing being checked for its presence in the queue
     * @return true if 'element' is in the queue
     */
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

    /**
     *
     * @return true if the queue is empty
     */
    public boolean isEmpty(){
        return head == null;
    }

    /**
     *
     * @return number of elements in the queue
     */
    public int size(){
        return size;
    }

    /**
     * removes and returns the first element in the queue
     * @return the first element in the queue
     */
    public T removeFront(){
        T data = head.data;
        head = head.next;
        size--;
        if (isEmpty()){
            tail = null;
        }
        return data;
    }

    /**
     * resets the queue to empty
     */
    public void clear(){
        head = null;
        tail = null;
        size = 0;
    }

    /**
     *
     * @param other the reference object with which to compare.
     * @return true if the queues are equal
     */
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

    public String toString(){
        if (isEmpty()){
            return "Head -> null <- tail";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Front");
        Node<T> current = head;
        while (current != null){
            sb.append(" -> [").append(current.data).append("]");
            current = current.next;
        }
        sb.append(" <- tail");

        return sb.toString();
    }

    //main for testing queue
    static void main() {
        CustomQueue<Integer> queue = new CustomQueue<>();

        System.out.println("Queue: " + queue);
        for (int i = 0; i < 10; i++) {
            queue.addRear(i);
        }
        System.out.println("Queue: " + queue);

        System.out.println("Front: " + queue.getFront());

        for (int i = 0; i < 3; i++) {
            System.out.println("Removed front: " + queue.removeFront());
        }

        System.out.println("*************************");

        System.out.println("Contains '5': " + queue.contains(5));
        System.out.println("Contains '-3': " + queue.contains(-3));

        System.out.println("Is empty: " + queue.isEmpty());
        queue.clear();
        System.out.println("cleared");
        System.out.println("Is empty: " + queue.isEmpty());

        System.out.println("*************************");

        CustomQueue<Integer> queue2 = new CustomQueue<>();

        System.out.println("Queue: " + queue);
        System.out.println("Queue2: " + queue2);
        System.out.println("queues are equal: " +  queue.equals(queue2));

        queue.addRear(100);

        System.out.println("Queue: " + queue);
        System.out.println("Queue2: " + queue2);
        System.out.println("queues are equal: " +  queue.equals(queue2));

        for (int i = 0; i < 4; i++) {
            queue.addRear(i * 200);
        }

        System.out.println("testing for each loop (iterative)");
        for (int i : queue){
            System.out.println(i);
        }

    }
}
