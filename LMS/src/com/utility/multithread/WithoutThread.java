package com.utility.multithread;

public class WithoutThread {

    void main() throws InterruptedException{
        long startTime = System.currentTimeMillis();
    uploadVideos("Java");
    uploadVideos("SQL");
    uploadVideos("CPP");

    IO.println("Uploads Took "+(System.currentTimeMillis()-startTime));
    }
    static void uploadVideos(String course) throws InterruptedException{

            IO.println("Thread "+ Thread.currentThread().getName()
            + " is Uploading " + course + " video " );

            Thread.sleep(1000);

    }
}
