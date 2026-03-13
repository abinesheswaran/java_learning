package org.vendingmachine;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrencyMastery {
    private static int unsafeCounter = 0;

    private static AtomicInteger safeCounter = new AtomicInteger(0);

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        //Task A
        executor.submit(()->System.out.println("Task A running on: " + Thread.currentThread().getName()));
        //Task B
        Future<Integer> futureResult = executor.submit(()->{
            System.out.println("Task B computing on: " + Thread.currentThread().getName());
            Thread.sleep(1000);
            return 42;
        });

        System.out.println("Result from Task B: " + futureResult.get());

        for(int i=0;i<1000;i++){
            executor.submit(()->{
               unsafeCounter++;
                safeCounter.incrementAndGet();
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Expected Count: 1000");
        System.out.println("Unsafe Count (Standard int): " + unsafeCounter + " (Notice data loss!)");
        System.out.println("Safe Count (AtomicInteger): " + safeCounter.get() + " (Perfect accuracy!)");
    }
}
