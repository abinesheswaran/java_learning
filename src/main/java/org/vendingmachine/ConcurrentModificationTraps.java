package org.vendingmachine;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentModificationTraps {
    public static void main(String[] args) {
        testFailFast();
        //testFailSafe();

//        List<String> list = new ArrayList();
//        list.add("Apple");
//        list.add("Banana");
//        list.add("Orange");
//        list.add("Grape");
//
//        System.out.println(list);
//        list.remove("Orange");
//        System.out.println(list);
    }
    private static void testFailFast() {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Grape");

        for(String fruit: list){
            System.out.println(fruit);
            if(fruit.equals("Banana")){
                list.remove(fruit);
            }
        }
    }
    private static void testFailSafe() {
        List<String> list = new CopyOnWriteArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        for(String fruit:list){
            if(fruit.equals("Banana")){
                list.remove(fruit);
            }
        }
        System.out.println("Final Safe List: " + list);
    }
}
