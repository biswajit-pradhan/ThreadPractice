package com.thread;

public class CreateThreadUsingRunnableInterface {

  public static void main(String[] args) {
//    Thread t1 = new Thread(new Task1());
//    Thread t2 = new Thread(new Task1());
//    t1.start();
//    t2.start();
    
//    Thread t3=new Thread(new Task2(),"Worker-1");
//    Thread t4=new Thread(new Task2(),"Worker-2");
//    t3.start();
//    t4.start();
    
    //below is the functional way to write it
    Thread t5=new Thread(()->{
      for(int i=1;i<4;i++) {
        System.out.println(Thread.currentThread().getName()+"-"+i);
      }
    });
    
    t5.start();
    
  }
}

class Task1 implements Runnable {
  @Override
  public void run() {
    System.out.println("running in: " + Thread.currentThread().getName());
  }
}

class Task2 implements Runnable{
  @Override
  public void run() {
    for(int i=1;i<4;i++) {
      System.out.println(Thread.currentThread().getName()+"-"+i);
    }
  }
}
