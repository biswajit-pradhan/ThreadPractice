package com.thread;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*Producer and Consumer is a classic multithreading concept where one or more producer threads generate data and place
 *  it into a shared buffer, while consumer threads remove and process that data. The producer must wait when the buffer
 *   is full, and the consumer must wait when the buffer is empty. Synchronization using wait() and notify() ensures safe
 *    communication, prevents race conditions, and maintains data consistency between threads.*/
public class ProducerConsumerIssue {

  public static void main(String[] args) {
    
    Buffer buffer = new Buffer();

//    Thread producer = new Thread(new Producer(buffer), "Producer");
//    Thread consumer = new Thread(new Consumer(buffer), "Consumer");
//
//    producer.start();
//    consumer.start();
    
    ExecutorService executor=Executors.newFixedThreadPool(2);
    executor.submit(new Producer(buffer));
    executor.submit(new Consumer(buffer));
    
    executor.shutdown();
  }
}

class Consumer implements Runnable {
  private final Buffer buffer;

  public Consumer(Buffer buffer) {
    this.buffer = buffer;
  }

  public void run() {
    try {
      for (int i = 1; i <= 5; i++) {
        buffer.consume();
        Thread.sleep(800);
      }
    } catch (Exception e2) {
    }
  }
}

class Producer implements Runnable {
  private final Buffer buffer;

  public Producer(Buffer buffer) {
    this.buffer = buffer;
  }

  public void run() {
    try {
      for (int i = 1; i <= 5; i++) {
        buffer.produce(i);
        Thread.sleep(500);
      }
    } catch (Exception e1) {
    }
  }
}

class Buffer {

  private final Queue<Integer> queue = new LinkedList<>();
  private final int CAPACITY = 3;

  public synchronized void produce(int value) throws InterruptedException {
    if (queue.size() == CAPACITY) {
      wait();
    }
    queue.add(value);
    System.out.println("Produced " + value);
    notifyAll();
  }

  public synchronized int consume() throws InterruptedException {
    while (queue.isEmpty()) {
      wait();
    }
    int value = queue.poll();
    System.out.println("Consumed " + value);
    notifyAll();
    return value;
  }
}