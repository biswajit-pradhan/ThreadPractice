package com.thread.codings;

public class HelloWorldAlternatively {

  public static void main(String[] args) {
    Alternative alt=new Alternative(10);
    Thread hello=new Thread(()->{
      try {
        alt.printHello();
      }catch(Exception e) {}
    });
    
    Thread world=new Thread(()->{
      try {
        alt.printWorld();
      }catch(Exception e) {}
    });
    
    hello.start();
    world.start();
    
  }
}

class Alternative{
  private int count=0;
  private final int limit;
  
  public Alternative(int limit) {
    this.limit=limit;
  }
  
  public synchronized void printHello() throws InterruptedException {
    while(count<limit) {
      if(count%2==0) {
        System.out.println("Hello");
        count++;
        notify();
      }else {
        wait();
      }
    }
  }
  
  public synchronized void printWorld() throws InterruptedException{
    while(count<limit) {
      if(count%2==1) {
        System.out.println("World");
        count++;
        notify();
      }else {
        wait();
      }
    }
  }
  
}