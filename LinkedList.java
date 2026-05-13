// // Christian Dwamenah Opoku
// Purpose:
// A simple linked list implementation that also implements the Queue interface.
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class LinkedList<T> implements Queue<T>, Iterable<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }

        public T getData() {
            return data;
        }

        public void setNext(Node n) {
            this.next = n;
        }

        public Node getNext() {
            return next;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // insert at head
    public void add(T item) {
        Node n = new Node(item);
        n.next = head;
        head = n;

        if (size == 0) {
            tail = n;
        }

        size++;
    }

    public void add(int index, T item) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + " Size: " + size);
        }

        if (index == 0) {
            add(item);
            return;
        }

        if (index == size) {
            offer(item);
            return;
        }

        Node prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }

        Node n = new Node(item);
        n.next = prev.next;
        prev.next = n;
        size++;
    }

    @Override
    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean contains(Object o) {
        for (Node cur = head; cur != null; cur = cur.next) {
            if (Objects.equals(cur.data, o)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LinkedList<?>)) return false;

        LinkedList<?> other = (LinkedList<?>) o;

        if (this.size != other.size) return false;

        Node a = this.head;
        Iterator<?> it = other.iterator();

        while (a != null && it.hasNext()) {
            Object bObj = it.next();
            if (!Objects.equals(a.data, bObj)) {
                return false;
            }
            a = a.next;
        }

        return a == null && !it.hasNext();
    }

    public T get(int index) {
        checkIndex(index);

        Node cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // remove head
    public T remove() {
        if (head == null) {
            throw new IndexOutOfBoundsException("remove from empty list");
        }

        T val = head.data;
        head = head.next;
        size--;

        if (size == 0) {
            tail = null;
        }

        return val;
    }

    public T remove(int index) {
        checkIndex(index);

        if (index == 0) {
            return remove();
        }

        Node prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }

        Node target = prev.next;
        prev.next = target.next;

        if (target == tail) {
            tail = prev;
        }

        size--;
        return target.data;
    }

    // queue: add to tail
    @Override
    public void offer(T item) {
        Node n = new Node(item);

        if (isEmpty()) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }

        size++;
    }

    // queue: look at front
    @Override
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return head.data;
    }

    // queue: remove from front
    @Override
    public T poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + " Size: " + size);
        }
    }

    private class LLIterator implements Iterator<T> {
        private Node cur;

        public LLIterator(Node head) {
            this.cur = head;
        }

        @Override
        public boolean hasNext() {
            return cur != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }

            T val = cur.data;
            cur = cur.next;
            return val;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("remove not supported");
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new LLIterator(this.head);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        boolean first = true;

        while (cur != null) {
            if (!first) sb.append(" ");
            sb.append(cur.data);
            first = false;
            cur = cur.next;
        }

        return sb.toString();
    }

    // test case
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<Integer>();

        ll.add(2);
        ll.add(1);
        ll.add(0);
        System.out.println(ll); // 0 1 2

        ll.offer(3);
        ll.offer(4);
        System.out.println(ll); // 0 1 2 3 4

        System.out.println(ll.peek()); // 0
        System.out.println(ll.poll()); // 0
        System.out.println(ll);        // 1 2 3 4
    }
}