package com.utility.multithread;

public class SynchronizedDemo {
    static long count =0;

    static synchronized void increment() {

        count++;
    }
    void main() throws InterruptedException {  //here the operations are synchronized which means one thread can access the
        // + thread at one time ,here either t1 can increment the count or t2 not both at the same time ...so we can acheive the
        // + count 20000

        Runnable task = () ->{
            for(int i = 1;i<=10000;i++) {
                increment();
            }
        };
     Thread t1 =new Thread(task);

     Thread t2 = new Thread(task);

     t1.start();
     t2.start();
     t1.join();
     t2.join();
     IO.println("Count :"+count);
    }
}
