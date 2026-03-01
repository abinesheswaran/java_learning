package org.vendingmachine;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Owner owner = new Owner("muni", new Car("Honda","S3"));
        owner.startCar();
    }
}