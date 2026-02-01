package com.thread.codings;

public class Print1To10 {
  public static void main(String[] args) {
    P p = new P(100);
    Thread t1 = new Thread(() -> {
      try {
        p.printNumbers(0);
      } catch (Exception e) {
      }
    });

    Thread t2 = new Thread(() -> {
      try {
        p.printNumbers(1);
      } catch (Exception e) {
      }
    });

    Thread t3 = new Thread(() -> {
      try {
        p.printNumbers(2);
      } catch (Exception e) {
      }
    });

    t1.start();
    t2.start();
    t3.start();
  }
}

class P {

  private final int limit;
  private int number = 1;

  public P(int limit) {
    this.limit = limit;
  }

  public synchronized void printNumbers(int threadId) {
    while (true) {
      while (number % 3 != threadId && number <= limit) {
        try {
          wait();
        } catch (Exception e) {
          Thread.currentThread().interrupt();
          return;
        }

      }

      while (number > limit) {
        notifyAll();
        return;
      }

      System.out.println("Thread " + threadId + " Number: " + number++);
      notifyAll();

    }

  }
}
