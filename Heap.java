
/**
 * Heap.java
 *
 * Purpose:
 * Implements a generic array-based binary heap that satisfies the
 * PriorityQueue<T> interface. By default, this heap behaves as a min-heap,
 * but it can also be configured as a max-heap through the constructor.
 *
 * A heap maintains:
 * 1. Heap order property:
 *    Every parent has priority over its children.
 * 2. Complete tree shape:
 *    The tree is filled from left to right.
 *
 * Representation:
 * This heap is stored in an ArrayList, where:
 * - parent index = (child - 1) / 2
 * - left child index = 2 * parent + 1
 * - right child index = 2 * parent + 2
 *
 * @param <T> the type of data stored in the heap
 */

import java.util.ArrayList;
import java.util.Comparator;

public class Heap<T> implements PriorityQueue<T> {

    /** Comparator used to determine item priority. */
    private Comparator<T> comparator;

    /** ArrayList used to store heap elements. */
    private ArrayList<T> heap;

    /**
     * Constructs a heap with the given comparator.
     * By default, this creates a min-heap.
     *
     * @param comparator comparator used to determine priority
     */
    public Heap(Comparator<T> comparator) {
        this(comparator, false);
    }

    /**
     * Constructs a heap with the given comparator.
     * If maxHeap is true, the comparator is reversed so the structure
     * behaves like a max-heap.
     *
     * @param comparator comparator used to determine priority
     * @param maxHeap true for max-heap, false for min-heap
     */
    public Heap(Comparator<T> comparator, boolean maxHeap) {
        if (maxHeap) {
            this.comparator = (a, b) -> comparator.compare(b, a);
        } else {
            this.comparator = comparator;
        }

        this.heap = new ArrayList<>();
    }

    /**
     * Swaps the values at two indices in the heap.
     *
     * @param idx1 first index
     * @param idx2 second index
     */
    private void swap(int idx1, int idx2) {
        T temp = heap.get(idx1);
        heap.set(idx1, heap.get(idx2));
        heap.set(idx2, temp);
    }

    /**
     * Returns the parent index of the given child index.
     *
     * @param idx child index
     * @return parent index
     */
    private int getParentIdx(int idx) {
        return (idx - 1) / 2;
    }

    /**
     * Returns the left child index of the given parent index.
     *
     * @param idx parent index
     * @return left child index
     */
    private int getLeftChildIdx(int idx) {
        return 2 * idx + 1;
    }

    /**
     * Returns the right child index of the given parent index.
     *
     * @param idx parent index
     * @return right child index
     */
    private int getRightChildIdx(int idx) {
        return 2 * idx + 2;
    }

    /**
     * Returns true if item1 has higher priority than item2.
     *
     * @param item1 first item
     * @param item2 second item
     * @return true if item1 has higher priority
     */
    private boolean hasHigherPriority(T item1, T item2) {
        return comparator.compare(item1, item2) < 0;
    }

    /**
     * Moves the item at index idx upward until the heap property is restored.
     *
     * @param idx index of the item to bubble up
     */
    private void bubbleUp(int idx) {
        if (idx <= 0) {
            return;
        }

        int parentIdx = getParentIdx(idx);

        if (hasHigherPriority(heap.get(idx), heap.get(parentIdx))) {
            swap(idx, parentIdx);
            bubbleUp(parentIdx);
        }
    }

    /**
     * Moves the item at index idx downward until the heap property is restored.
     *
     * @param idx index of the item to bubble down
     */
    private void bubbleDown(int idx) {
        int leftIdx = getLeftChildIdx(idx);
        int rightIdx = getRightChildIdx(idx);

        // No children
        if (leftIdx >= size()) {
            return;
        }

        // Assume left child is better first
        int bestChildIdx = leftIdx;

        // If right child exists and has at least as high priority as left,
        // choose the right child
        if (rightIdx < size() &&
            comparator.compare(heap.get(rightIdx), heap.get(leftIdx)) <= 0) {
            bestChildIdx = rightIdx;
        }

        // Swap with better child if needed
        if (hasHigherPriority(heap.get(bestChildIdx), heap.get(idx))) {
            swap(idx, bestChildIdx);
            bubbleDown(bestChildIdx);
        }
    }

    /**
     * Returns the number of items in the heap.
     *
     * @return size of the heap
     */
    @Override
    public int size() {
        return heap.size();
    }

    /**
     * Returns, but does not remove, the item of highest priority.
     *
     * @return root item, or null if the heap is empty
     */
    @Override
    public T peek() {
        if (size() == 0) {
            return null;
        }
        return heap.get(0);
    }

    /**
     * Adds a new item to the heap.
     *
     * @param item item to add
     */
    @Override
    public void offer(T item) {
        heap.add(item);
        bubbleUp(size() - 1);
    }

    /**
     * Removes and returns the item of highest priority.
     *
     * @return removed root item, or null if the heap is empty
     */
    @Override
    public T poll() {
        if (size() == 0) {
            return null;
        }

        T removedItem = heap.get(0);

        if (size() == 1) {
            heap.remove(0);
            return removedItem;
        }

        heap.set(0, heap.remove(size() - 1));
        bubbleDown(0);

        return removedItem;
    }

    /**
     * Updates the priority position of the given item.
     *
     * @param item the item whose priority may have changed
     */
    @Override
    public void updatePriority(T item) {
        for (int i = 0; i < size(); i++) {
            if (heap.get(i).equals(item)) {
                bubbleUp(i);
                bubbleDown(i);
                return;
            }
        }
    }

    /**
     * Returns a sideways tree-style string representation of the heap.
     *
     * @return string representation of the heap
     */
    @Override
    public String toString() {
        int depth = 0;
        return toString(0, depth);
    }

    /**
     * Recursive helper for toString().
     *
     * @param idx current node index
     * @param depth current depth in the tree
     * @return string representation from this node downward
     */
    private String toString(int idx, int depth) {
        if (idx >= this.size()) {
            return "";
        }

        String left = toString(getLeftChildIdx(idx), depth + 1);
        String right = toString(getRightChildIdx(idx), depth + 1);

        String myself = "\t".repeat(depth) + this.heap.get(idx) + "\n";
        return right + myself + left;
    }

    /**
     * Basic test case.
     */
    public static void main(String[] args) {
        Comparator<Integer> comp = Integer::compareTo;

        Heap<Integer> minHeap = new Heap<>(comp);

        minHeap.offer(10);
        minHeap.offer(4);
        minHeap.offer(15);
        minHeap.offer(2);
        minHeap.offer(8);
        minHeap.offer(1);

        System.out.println("Min-Heap:");
        System.out.println(minHeap);

        System.out.println("Peek: " + minHeap.peek());
        System.out.println("Poll: " + minHeap.poll());
        System.out.println("After poll:");
        System.out.println(minHeap);

        Heap<Integer> maxHeap = new Heap<>(comp, true);

        maxHeap.offer(10);
        maxHeap.offer(4);
        maxHeap.offer(15);
        maxHeap.offer(2);
        maxHeap.offer(8);
        maxHeap.offer(1);

        System.out.println("Max-Heap:");
        System.out.println(maxHeap);

        System.out.println("Peek: " + maxHeap.peek());
        System.out.println("Poll: " + maxHeap.poll());
        System.out.println("After poll:");
        System.out.println(maxHeap);
    }
}


