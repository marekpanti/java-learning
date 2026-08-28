package com.example.app;

public class Main {
    public static void main(String[] args) {
        // Instantiate child class
        Dog myDog = new Dog("Buddy", "Golden Retriever");
        myDog.makeSound();

        // Instantiate inner class using the parent instance
        Animal.HealthRecord record = myDog.new HealthRecord(true);
        record.printStatus();
    }
}