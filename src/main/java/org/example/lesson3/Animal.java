package org.example.lesson3;

public abstract class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.setName(name);
        this.setAge(age);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age < 0) {
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public void makeSound() {
    }

    public void printInfo() {
        String info = this.name + " " + this.age;
        System.out.println(info);
    }
}
