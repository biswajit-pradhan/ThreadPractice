package com.thread;

public class Demo {
  public static void main(String[] args) {
    System.out.println(Thread.currentThread().getName()); // Returns the current thread’s name
//    System.out.println(Thread.currentThread().countStackFrames()); // Deprecated Count how many methods are on the call stack
    System.out.println(Thread.currentThread().getId()); // Returns a unique ID assigned by JVM
    System.out.println(Thread.currentThread().getPriority()); /*
                                                               * Hint to OS scheduler. 1 (MIN_PRIORITY) 5
                                                               * (NORM_PRIORITY) ← default 10 (MAX_PRIORITY)
                                                               */
    System.out.println(Thread.currentThread()
        .hashCode()); /* Object hash code of the Thread instance. Used in collections like HashMap */
    System.out.println(Thread.currentThread().isAlive()); // true if thread has started and not yet terminated
    System.out.println(Thread.currentThread().isDaemon()); /* true → daemon thread , false → user thread */
    System.out.println(Thread.currentThread().isInterrupted()); /*
                                                                 * Checks if interrupt flag is set. Does NOT stop the
                                                                 * thread. Interrupt is a signal, not a force stop
                                                                 */
    System.out
        .println(Thread.currentThread().isVirtual()); /* true → virtual thread. false → platform (OS) thread JAVA 21+ */

  }

}
