package org.vendingmachine;

public class Dog extends Animal{

    public Dog(int id, String name, int age, String gender) {
        super(id, name, age, gender);
    }
     public void makeSound(){
        System.out.println(super.getName()+ " Making Sound");
        System.out.println("Bow Bow!!");
     }
}
