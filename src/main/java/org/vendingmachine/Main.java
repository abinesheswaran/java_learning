package org.vendingmachine;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Animal animal = new Dog(1,"Puppy",10,"male");
        animal.makeSound();
    }
}