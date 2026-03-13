package org.vendingmachine;

import java.util.ArrayList;
import java.util.List;

public class MemoryAndOOPTraps {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";
        System.out.println(s1 == s2);
        String s3 = new String("Java");
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));

        int[] myArray = {1, 2, 3, 4, 5};
        System.out.println(myArray[0]);
        trickTheArray(myArray);
        System.out.println(myArray[0]);

        List<Integer> myList = new ArrayList<>();
        myList.add(1);
        myList.add(2);
        myList.add(3);

        Immutable i = new Immutable(myList);
        myList.add(4);
        System.out.println(myList);
        List<Integer> al = i.get();
        al.add(5);
        System.out.println(al);
    }
    public static void trickTheArray(int[] myArray) {
        myArray[0] = 10;
    }
}

class Immutable {
    private List<Integer> myList;
    public Immutable(List<Integer> myList) {
        this.myList = myList;
    }
    public List<Integer> get() {
        return new ArrayList<>(myList);
    }
}
