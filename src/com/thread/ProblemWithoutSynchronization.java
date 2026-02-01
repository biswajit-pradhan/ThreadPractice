package com.thread;

public class ProblemWithoutSynchronization {

  public static void main(String[] args) throws Exception {
    Counter counter=new Counter();
    Runnable task= ()->{
      for(int i=0;i<1000;i++) {
        counter.increment();
//        System.out.println(counter.count);
      }
    };
    
    Thread t1=new Thread(task);
    Thread t2=new Thread(task);
    
    t1.start();
    t2.start();
    
    t1.join();
    t2.join();
    
    System.out.println(counter.count);
  }
}

class Counter{
  int count=0;
 
  /*without synchronized race condition happen here. as both threads are trying to modify the count variable at the same time*/
  synchronized void increment() {
    count++;
  }
}