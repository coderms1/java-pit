// Virtual Pet GUI Assignment
// CIT-215: Java - Professor Hoffman
// Author: Matthew Simone
// Due Date: 3-4-2025

// File: Pet Class (Pet.java)

import java.util.Random;


public class Pet {
    private String name;
    private int energy;
    private int health;
    private int happiness;
    private Random random = new Random();


    public Pet(String name, int energy, int health, int happiness) {
        this.name = name;
        this.energy = energy;
        this.health = health;
        this.happiness = happiness;
    }

    // TIMER METHOD that decreases either ENERGY or HAPPINESS depending on HEALTH level
    public void initTimer() {
        if (health < 50) {
            int decrease = random.nextInt(11) + 5;
            if (random.nextInt(100) < 20) {
                decrease *= 2;
            }
            decrease("energy", decrease, decrease);
        } else if (health > 50) {
            int decrease = random.nextInt(11) + 5;
            if (random.nextInt(100) < 20) {
                decrease *= 2;
            }
            decrease("happiness", decrease, decrease);
        }
    }
    // DECREASE method - randomizes the stats that are docked
    public void decrease(String stat, int min, int max) {
        int decrease = random.nextInt(max - min + 1) + min;
        if (stat.equals("energy")) {
            energy -= decrease;
            if (energy < 0) energy = 0;
        } else if (stat.equals("health")) {
            health -= decrease;
            if (health < 0) health = 0;
        } else if (stat.equals("happiness")) {
            happiness -= decrease;
            if (happiness < 0) happiness = 0;
        }
    }

    // METHOD to DECREASE HEALTH by random amount (**will apply if energy or health are 0**)
    public void decreaseHealth() {
        int decrease = random.nextInt(11) + 5; // Random decrease between 5 and 15
        if (random.nextInt(100) < 20) { // This spices things up a bit by giving a 20% 2x Possibility! :)
            decrease *= 2;
        }
        health -= decrease;
        if (health < 0) health = 0;
    }

    // FEED method
    public void feed() {
        energy += 5;
        health += 10;
        happiness += 5;
        if (health > 100) health = 100;
        if (energy > 100) energy = 100;
        if (health < 0) health = 0;
    }

    // PLAY method
    public void play() {
        decrease("energy", 10, 20);
        decrease("health", 5, 10);
        happiness += 20;
        if (happiness > 100) happiness = 100;
    }

    // SLEEP method
    public void sleep() {
        energy += 20;
        health += 5;
        decrease("happiness", 5, 15);
        if (energy > 100) energy = 100;
        if (health > 100) health = 100;
        if (happiness < 0) happiness = 0;
    }


    // Here are my GETTERS
    public String getName() { return name; }
    public int getEnergy() { return energy; }
    public int getHealth() { return health; }
    public int getHappiness() { return happiness; }
    public boolean isDead() { return health <= 0; }

    // Here are my SETTERS
    public void setName(String name) { this.name = name; }
    public void setEnergy(int energy) { this.energy = energy; }
    public void setHealth(int health) { this.health = health; }
    public void setHappiness(int happiness) { this.happiness = happiness; }
}