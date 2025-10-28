package com.pluralsight;

import java.util.Random;

public class SuperVillan extends SuperPerson{
    public SuperVillan(String name,int health,int Badness){
        super (name,health);
        this.experience = Badness;



    }
    public void fight(SuperPerson opponent) {
        Random rand = new Random();
        //returns a whole number bet. 0-100
        int baseDamage = rand.nextInt(101);

        int totalDamage = baseDamage + this.experience;

        if (baseDamage == 0) {
            System.out.println(this.getName() + "Miss!");
        } else {
            System.out.println("lands a duppy punch on " + opponent.getName());
            opponent.takeDamage(totalDamage);
        }
    }
}


