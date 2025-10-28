package com.pluralsight;

import java.util.Random;

public class SuperHero extends  SuperPerson {

    public SuperHero(String name, int Health, int powerLevel) {
        super(name, Health);
        this.experience = powerLevel;
    }

    public void fight(SuperPerson opponent) {
        Random rand = new Random();
        //returns a whole number bet. 0-100
        int baseDamage = rand.nextInt(101);

        int totalDamage = baseDamage + this.experience;

        if (baseDamage == 0) {
            System.out.println(this.getName() + "Miss!");
        } else {
            System.out.println("lands a super punch on " + opponent.getName());
            opponent.takeDamage(totalDamage);
        }
    }
}



