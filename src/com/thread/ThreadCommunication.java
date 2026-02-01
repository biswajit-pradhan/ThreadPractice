package com.thread;

//wait() and notify()
public class ThreadCommunication {

  public static void main(String[] args) throws Exception {
    
    Shared s=new Shared();
    
    Thread wait1=new Thread(()->{
      try {
        s.doWait();
      }catch(Exception e) {}
    });
    
    Thread wait2=new Thread(()->{
      try {
        s.doWait();
      }catch(Exception e) {}
    });
    
    Thread notify=new Thread(()->{
      try {
        s.doNotify();
      } catch (InterruptedException e) {}
    });
    
    Thread notifyAll=new Thread(()->{
      try {
        s.doNotifyAll();
      }catch(InterruptedException e2) {}
    });
    
    wait1.start();
    wait2.start();
    
    Thread.sleep(1000);
    
//    notify.start(); //It will notify one thread to continue
    notifyAll.start(); //It will notify all threads to continue
    
  }
}

class Shared{
  synchronized void doWait() throws InterruptedException {
    System.out.println("Waiting Thread "+Thread.currentThread().getName());
    wait();
    System.out.println("Resuming Thread "+Thread.currentThread().getName());
  }
  
  synchronized void doNotify() throws InterruptedException{
    System.out.println("Notifying...");
    notify();
  }
  
  synchronized void doNotifyAll() throws InterruptedException{
    System.out.println("Notifying all...");
    notifyAll();
  }
}