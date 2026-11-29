package com.akashsingh.concurrency;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Thread-safe bounded buffer implementing the Producer-Consumer pattern using Java intrinsic locks.
 * Covered in IIT Kharagpur NPTEL Java Concurrency Module.
 * Author: Akash Kumar Singh (SBU Ranchi)
 */
public class ProducerConsumerBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public ProducerConsumerBuffer(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public synchronized void produce(T item) throws InterruptedException {
        while (queue.size() == capacity) {
            wait();
        }
        queue.add(item);
        notifyAll();
    }

    public synchronized T consume() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        T item = queue.poll();
        notifyAll();
        return item;
    }

    public synchronized int size() {
        return queue.size();
    }
}
