package org.vendingmachine;

public class Main {
    public static void main(String[] args) {
        int a = 1;
        char b = 'a';
        boolean c = true;
        float d = 3.14f;
        double e = 3.14;
        short s = 1;
        long l = 1;
        char cast = (char) 2+ (int)'1';
        System.out.println("cast: " + cast);
        System.out.println((char) 2+Character.getNumericValue('1'));
        System.out.println(2+ (int)'1');
        System.out.println("Hello world!");
    }
}