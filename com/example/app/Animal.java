package com.example.app;

public class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void makeSound() {
        System.out.println(name + " makes a generic animal sound.");
    }

    // Inner class dependent on the outer Animal class
    public class HealthRecord {
        private boolean isVaccinated;

        public HealthRecord(boolean isVaccinated) {
            this.isVaccinated = isVaccinated;
        }

        public void printStatus() {
            System.out.println(name + " vaccination status: " + isVaccinated);
        }
    }
}