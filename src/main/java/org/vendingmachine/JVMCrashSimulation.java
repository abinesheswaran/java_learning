package org.vendingmachine;

import java.util.ArrayList;
import java.util.List;

public class JVMCrashSimulation {

    public static void main(String[] args) {
        System.out.println("=== 1. JVM HEAP CRASH SIMULATION ===");
        System.out.println("Watch the console. We are going to intentionally exhaust the Heap memory...");

        // This list acts as our "Memory Leak".
        // Because the list is active and in scope, the GC cannot delete anything inside it.
        List<byte[]> memoryLeak = new ArrayList<>();

        try {
            int loopCounter = 1;
            while (true) {
                // Allocate exactly 1 Megabyte of memory per loop
                byte[] oneMegabyte = new byte[1024 * 1024];

                // Add the reference to our list. Now the GC can't touch it.
                memoryLeak.add(oneMegabyte);

                System.out.println("Allocated " + loopCounter + " MBs. GC cannot clean this up.");
                loopCounter++;

                // A tiny 5-millisecond sleep so you can watch the console fly
                Thread.sleep(5);
            }
        } catch (OutOfMemoryError e) {
            System.out.println("\n*** BOOM! THE JVM CRASHED! ***");
            System.out.println("Error Caught: " + e.toString());
            System.out.println("Why? The Old Generation filled up, a Major GC ran to save the application, but it couldn't free any space because our 'memoryLeak' list still held the references!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}