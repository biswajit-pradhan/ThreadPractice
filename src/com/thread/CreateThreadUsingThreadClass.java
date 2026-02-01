package com.thread;

public class CreateThreadUsingThreadClass {

  public static void main(String[] args) {
    T1 t1 = new T1();
    T1 t2 = new T1();
    t1.start();
    t2.start();
  }
}

class T1 extends Thread {

  @Override
  public void run() {
    System.out.println("Thread Running: " + Thread.currentThread().getName());
  }
}