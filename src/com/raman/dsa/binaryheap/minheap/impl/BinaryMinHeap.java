package com.raman.dsa.binaryheap.minheap.impl;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class BinaryMinHeap {
    private int[] heap;
    private int size;

    // 1. Default constructor with initial capacity
    public BinaryMinHeap(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.heap = new int[initialCapacity];
        this.size = 0;
    }

    // 2. Build-heap constructor from an existing array: O(n) time
    public BinaryMinHeap(int[] arr) {
        this.size = arr.length;
        this.heap = Arrays.copyOf(arr, Math.max(arr.length, 10));
        buildHeap();
    }

    // --- 0-Based Index Helpers ---
    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int leftChild(int i) {
        return 2 * i + 1;
    }

    private int rightChild(int i) {
        return 2 * i + 2;
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void ensureCapacity() {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
        }
    }

    // --- Recursive Heapify Operations ---

    /**
     * Recursive Sift-Down: restores Min-Heap property downward from index i.
     * Time: O(log n) | Stack Space: O(log n)
     */
    private void heapifyDown(int i) {
        int smallest = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < size && heap[left] < heap[smallest]) {
            smallest = left;
        }
        if (right < size && heap[right] < heap[smallest]) {
            smallest = right;
        }

        // Base case: smallest == i means parent <= both children
        if (smallest != i) {
            swap(i, smallest);
            heapifyDown(smallest);
        }
    }

    /**
     * Recursive Sift-Up: restores Min-Heap property upward from index i.
     * Time: O(log n) | Stack Space: O(log n)
     */
    private void heapifyUp(int i) {
        if (i <= 0) {
            return; // Base case: reached the root
        }

        int p = parent(i);
        if (heap[i] < heap[p]) {
            swap(i, p);
            heapifyUp(p);
        }
    }

    /**
     * Floyd's Build-Heap: calls recursive heapifyDown from the last non-leaf
     * node up to the root in O(n) total time.
     */
    private void buildHeap() {
        for (int i = (size / 2) - 1; i >= 0; i--) {
            heapifyDown(i);
        }
    }

    // --- Public Heap Operations ---

    /**
     * Returns the minimum element without removing it: O(1)
     */
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
        return heap[0];
    }

    /**
     * Inserts a new value into the heap: O(log n) amortized
     */
    public void insert(int val) {
        ensureCapacity();
        heap[size] = val;
        heapifyUp(size);
        size++;
    }

    /**
     * Removes and returns the minimum element (root): O(log n)
     */
    public int extractMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
        int min = heap[0];
        heap[0] = heap[size - 1];
        size--;

        if (size > 0) {
            heapifyDown(0);
        }
        return min;
    }

    /**
     * Decreases the value at index i to newVal: O(log n)
     */
    public void decreaseKey(int i, int newVal) {
        checkIndex(i);
        if (newVal > heap[i]) {
            throw new IllegalArgumentException("New value must be <= current value");
        }
        heap[i] = newVal;
        heapifyUp(i);
    }

    /**
     * Increases the value at index i to newVal: O(log n)
     */
    public void increaseKey(int i, int newVal) {
        checkIndex(i);
        if (newVal < heap[i]) {
            throw new IllegalArgumentException("New value must be >= current value");
        }
        heap[i] = newVal;
        heapifyDown(i);
    }

    /**
     * Updates index i to any newVal (sifts up or down as needed): O(log n)
     */
    public void updateKey(int i, int newVal) {
        checkIndex(i);
        int oldVal = heap[i];
        heap[i] = newVal;

        if (newVal < oldVal) {
            heapifyUp(i);
        } else if (newVal > oldVal) {
            heapifyDown(i);
        }
    }

    /**
     * Deletes and returns the element at arbitrary index i: O(log n)
     */
    public int deleteAt(int i) {
        checkIndex(i);
        int removed = heap[i];
        int lastVal = heap[size - 1];
        size--;

        if (i < size) {
            updateKey(i, lastVal);
        }
        return removed;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(heap, size));
    }

    // --- Driver Verification ---
    public static void main(String[] args) {
        BinaryMinHeap minHeap = new BinaryMinHeap(new int[]{50, 60, 65, 70, 80, 5});
        System.out.println("1. Initial buildHeap: " + minHeap); // [5, 60, 50, 70, 80, 65]

        minHeap.insert(12);
        System.out.println("2. After insert(12):  " + minHeap); // [5, 60, 12, 70, 80, 65, 50]

        System.out.println("3. peek():            " + minHeap.peek());       // 5
        System.out.println("4. extractMin():      " + minHeap.extractMin()); // 5
        System.out.println("   After extractMin:  " + minHeap); // [12, 60, 50, 70, 80, 65]

        minHeap.decreaseKey(4, 3); // 80 -> 3
        System.out.println("5. After decreaseKey: " + minHeap); // [3, 12, 50, 70, 60, 65]

        minHeap.increaseKey(0, 55); // 3 -> 55
        System.out.println("6. After increaseKey: " + minHeap); // [12, 55, 50, 70, 60, 65]

        minHeap.deleteAt(1); // Remove 55
        System.out.println("7. After deleteAt(1): " + minHeap); // [12, 60, 50, 70, 65]
    }
}