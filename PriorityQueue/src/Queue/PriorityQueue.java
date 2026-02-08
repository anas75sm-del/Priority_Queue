package Queue;

import java.util.Comparator;
import java.util.Arrays;

/**
 * A generic PriorityQueue implementation based on a min-heap binary tree.
 * The elements of the priority queue are ordered according to their
 * {@linkplain Comparable natural ordering}, or by a {@link Comparator}
 * provided at queue construction time.
 *
 * <p>The head of this queue is the <em>least</em> element with respect to
 * the specified ordering. If multiple elements are tied for least value,
 * the head is one of those elements -- ties are broken arbitrarily.</p>
 *
 * @param <T> the type of elements held in this queue, must be Comparable
 */
public class PriorityQueue<T extends Comparable<T>> {

    /**
     * The array buffer into which the elements of the priority queue are stored.
     */
    private T[] heap;

    /**
     * The number of elements in the priority queue.
     */
    private int size;

    /**
     * The comparator, or null if priority queue uses elements' natural ordering.
     */
    private Comparator<T> comparator;

    /**
     * Creates a {@code PriorityQueue} with the default initial capacity (10)
     * that orders its elements according to their {@linkplain Comparable natural ordering}.
     */
    @SuppressWarnings("unchecked")
    public PriorityQueue() {
        heap = (T[]) new Comparable[10];
        size = 0;
    }

    /**
     * Creates a {@code PriorityQueue} with the default initial capacity
     * that orders its elements according to the specified comparator.
     *
     * @param comparator the comparator that will be used to order this priority queue.
     * If {@code null}, the {@linkplain Comparable natural ordering}
     * of the elements will be used.
     */
    @SuppressWarnings("unchecked")
    public PriorityQueue(Comparator<T> comparator) {
        heap = (T[]) new Comparable[10];
        size = 0;
        this.comparator = comparator;
    }

    /**
     * Compares two elements using the internal comparator if available,
     * otherwise relies on the elements' natural ordering.
     *
     * @param a the first object to be compared.
     * @param b the second object to be compared.
     * @return a negative integer, zero, or a positive integer as the
     * first argument is less than, equal to, or greater than the
     * second.
     */
    public int compare(T a, T b) {
        if (this.comparator != null) {
            return comparator.compare(a, b);
        } else {
            return a.compareTo(b);
        }
    }

    /**
     * Inserts the specified element into this priority queue.
     *
     * @param value the element to add.
     */
    public void add(T value) {
        ensureCapacity();
        heap[size] = value;
        int current = size;
        size++;

        // Bubble up (Heapify Up)
        while (current > 0 && compare(heap[parent(current)], heap[current]) > 0) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    /**
     * Checks if the backing array is full and increases its capacity if necessary.
     * The capacity is doubled when the limit is reached.
     */
    private void ensureCapacity() {
        if (size == heap.length - 1) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
    }

    /**
     * Swaps the elements at the two specified indices in the heap array.
     *
     * @param i the index of the first element.
     * @param j the index of the second element.
     */
    private void swap(int i, int j) {
        T temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    /**
     * Removes all of the elements from this priority queue.
     * The queue will be empty after this call returns.
     */
    public void clear() {
        size = 0;
        System.out.println("All elements removed");
    }

    /**
     * Retrieves, but does not remove, the head of this queue.
     *
     * @return the head of this queue.
     * @throws RuntimeException if this queue is empty.
     */
    public T peek() {
        if (size == 0) {
            throw new RuntimeException("empty");
        }
        return heap[0];
    }

    /**
     * Checks if the priority queue contains no elements.
     *
     * @return {@code true} if this queue contains no elements.
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Returns the number of elements in this collection.
     *
     * @return the number of elements in this queue.
     */
    public int size() {
        return this.size;
    }

    /**
     * Calculates the index of the parent element.
     *
     * @param i the index of the child.
     * @return the index of the parent.
     */
    private int parent(int i) {
        return (i - 1) / 2;
    }

    /**
     * Calculates the index of the left child.
     *
     * @param i the index of the parent.
     * @return the index of the left child.
     */
    private int left(int i) {
        return 2 * i + 1;
    }

    /**
     * Calculates the index of the right child.
     *
     * @param i the index of the parent.
     * @return the index of the right child.
     */
    private int right(int i) {
        return 2 * i + 2;
    }

    /**
     * Checks if the queue contains the specified element.
     *
     * @param obj the element to be checked for containment in this queue.
     * @return {@code true} if this queue contains the specified element.
     */
    private boolean contains(T obj) {
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(obj)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Removes a single instance of the specified element from this queue,
     * if it is present.
     *
     * @param obj the element to be removed from this queue, if present.
     * @return {@code true} if this queue changed as a result of the call.
     */
    public boolean remove(T obj) {
        int index = -1;
        // Linear search to find the element
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(obj)) {
                index = i;
                break;
            }
        }

        if (index == -1) return false;

        // Move last element to the removal index
        heap[index] = heap[size - 1];
        heap[size - 1] = null; // Help GC
        size--;

        if (index < size) {
            // Restore heap property
            heapifyDown(index);
            // It might also need to bubble up if the moved element is smaller than its new parent
            int current = index;
            while (current > 0 && compare(heap[parent(current)], heap[current]) > 0) {
                swap(current, parent(current));
                current = parent(current);
            }
        }
        return true;
    }

    /**
     * Retrieves and removes the head of this queue.
     *
     * @return the head of this queue.
     * @throws RuntimeException if this queue is empty.
     */
    public T poll() {
        if (size == 0) {
            throw new RuntimeException("Priority Queue is empty");
        }
        T result = heap[0];
        heap[0] = heap[size - 1];
        size--;

        if (size > 0) {
            heapifyDown(0);
        }
        return result;
    }

    /**
     * Recursive method to maintain the min-heap property by sinking a node
     * down the tree until it is smaller than both its children.
     *
     * @param i the index of the node to heapify.
     */
    private void heapifyDown(int i) {
        int smallest = i;
        int left = left(i);
        int right = right(i);

        if (left < size && compare(heap[left], heap[smallest]) < 0) {
            smallest = left;
        }
        if (right < size && compare(heap[right], heap[smallest]) < 0) {
            smallest = right;
        }

        if (smallest != i) {
            swap(i, smallest);
            heapifyDown(smallest);
        }
    }

    /**
     * Returns an array containing all of the elements in this queue.
     * The elements are in no specific order.
     *
     * @return an array containing all of the elements in this queue.
     */
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        return (T[]) Arrays.copyOf(heap, size);
    }
}