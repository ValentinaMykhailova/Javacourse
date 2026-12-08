package org.example.lesson3;

public class Main {
    static void main(String[] args) {

        Dog dog1 = new Dog("Barny", 2);
        dog1.makeSound();
        dog1.printInfo();
        dog1.fetch();

        Dog dog2 = new Dog("Odin", 8);
        dog2.makeSound();
        dog2.printInfo();
        dog2.fetch();

        Cat cat1 = new Cat("Viski", 1);
        cat1.makeSound();
        cat1.printInfo();

        Cat cat2 = new Cat("Groot", 12);
        cat2.makeSound();
        cat2.printInfo();


        Animal[] animals = new Animal[4];
        animals[0] = dog1;
        animals[1] = dog2;
        animals[2] = cat1;
        animals[3] = cat2;
        for (int i = 0; i < animals.length; i++) {
            animals[i].makeSound();
            animals[i].printInfo();

        }
     }

}
