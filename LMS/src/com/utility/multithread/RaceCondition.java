package com.utility.multithread;

public class RaceCondition {
    static long count=0;

    void main() throws InterruptedException{
        // Runnable interface allows to define the task for threads


        Runnable task = ()->{
            for(int i=0;i<10000;i++){  // here thread 1 and thread 2 tries to access(racing) for a resource (count)
                // + so the shared resource cannot be utilisied either by thread 1 or thread 2 so we cannot able to
                // acheive 20000 at sometimes ...we cannot gaurantee count becomes 20000 so the final output cannot be defined
                count++;
            }};
        Thread t1 =new Thread(task);
        Thread t2 =new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        IO.println("Count :"+count);
    }
}
