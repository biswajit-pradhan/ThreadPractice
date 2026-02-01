package com.thread.codings;

public class RaceCondition {
  public static void main(String[] args) {
    new Thread(new Race()).start();
    new Thread(new Race()).start();
  }
}

class Race implements Runnable{
  private int count=0;
  public void run() {
    for(int i=0;i<10;i++) {
      count+=i;
    }
    System.out.println(count);
  }
}