package com.utility.multithread;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    static Map<Integer,String> map =new ConcurrentHashMap<>();
void main() throws InterruptedException{
    Runnable task = () -> {
        for(int i=1;i<=10000;i++){
            map.put(i,"Record "+1);
        }
    };

    Thread t1 =new Thread(task);
    Thread t2 =new Thread(task);

    t1.start();
    t2.start();
    t1.join();
    t2.join();

    IO.println("Number of Records :inside map :" + map.size());
}
}
