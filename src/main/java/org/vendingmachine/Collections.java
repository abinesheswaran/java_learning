package org.vendingmachine;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Collections {
    public static void main(String[] args) {
        List<String> arrayList = new ArrayList<String>();
        List<String> linkedList = new LinkedList<String>();
        linkedList.add("a");
        linkedList.add("b");
        linkedList.add("c");
        linkedList.add("d");

        linkedList.remove("b");

        System.out.println(linkedList);
    }
}
