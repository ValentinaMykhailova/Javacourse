package org.example.lesson3;

public class Dog extends Animal {

    private String breed;

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }

    public String getBreed() {
        return this.breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void fetch() {
        System.out.println(this.getName() + " приносит палку");
    }

}
