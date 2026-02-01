package com.thread.codings;

public class EvenOdd2 {

  public static void main(String[] args) {
    A a = new A(10);
    Thread t1 = new Thread(() -> {
      try {
        a.printEven();
      } catch (Exception e) {
      }
    },"1");

    Thread t2 = new Thread(() -> {
      try {
        a.printOdd();
      } catch (Exception e) {
      }
    },"2");

    t1.start();
    t2.start();
  }
}

class A {
  private final int limit;
  private int number = 1;

  public A(int limit) {
    this.limit = limit;
  }

  public synchronized void printEven() throws InterruptedException {
    while (number <= limit) {
      while (number % 2 != 0) {
        wait();
      }
      System.out.println("Thread: " + Thread.currentThread().getName() + "Number: " + number++);
      notifyAll();
    }
  }

  public synchronized void printOdd() throws InterruptedException {
    while (number <= limit) {
      while (number % 2 == 0) {
        wait();
      }
      System.out.println("Thread: " + Thread.currentThread().getName() + "Number: " + number++);
      notifyAll();
    }
  }
}
