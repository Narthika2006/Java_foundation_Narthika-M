package com.utility.multithread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadsWithExecutor {
    String[] emails ={
            "rav@gmail.com",
            "nar@gmail.com",
            "pooj@gmail.com",
            "poova@gmail.com",
            "ns@gmail.com"
    };
void main() throws InterruptedException{
    ExecutorService executor = Executors.newFixedThreadPool(2);

    for(String email : emails){
        Thread thread =new Thread(
                () ->{
                    try{
                        sendEmail(email);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );
        thread.start();
    }
}
    static void sendEmail(String email) throws InterruptedException{
        //if(email.equals("nar@gmail.com")){
            //Thread.sleep(90000);
        //}
        IO.println("Current Thread :"+Thread.currentThread().getName() + "Email :"+email);
    }
}
