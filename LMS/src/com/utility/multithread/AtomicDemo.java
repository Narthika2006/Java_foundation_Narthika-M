package com.utility.multithread;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicDemo {
    //An Alternative way to Synchronized
    AtomicInteger count = new AtomicInteger(0);
    void main() throws InterruptedException{
        Runnable task = ()->{
            for(int i=1;i<=20000;i++){
                count.getAndIncrement();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 =new Thread(task);

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        IO.println("Count :"+count);
    }
}
