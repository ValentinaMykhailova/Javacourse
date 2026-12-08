package org.example.lesson3;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

}
