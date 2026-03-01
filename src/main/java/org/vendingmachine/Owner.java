package org.vendingmachine;

public class Owner {
    private String name;
    private Car car;

    public Owner(String name, Car car) {
        this.name = name;
        this.car = car;
    }
    public void startCar(){
        System.out.println(this.name + " is starting his "+ this.car.toString());
    }
}
