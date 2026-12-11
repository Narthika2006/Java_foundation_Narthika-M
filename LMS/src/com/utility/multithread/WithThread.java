package com.utility.multithread;

import com.entity.Course;

public class WithThread {

    void main() throws InterruptedException{
        long startTime = System.currentTimeMillis();
        Thread thread1 = new Thread(
                () ->{
                    try{
                        upload("JAVA");
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        Thread thread2 = new Thread(
                () ->{
                    try{
                        upload("SQL");
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        Thread thread3 = new Thread(() ->{
            try {
                upload("CPP");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        });
        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();
        IO.println("Total Uploads Took " + (System.currentTimeMillis()-startTime));

    }


    static void upload(String course) throws InterruptedException{

           IO.println("Thread "+Thread.currentThread().getName()+" is Uploading "
           + course + " video");

           Thread.sleep(1000);

    }
}
