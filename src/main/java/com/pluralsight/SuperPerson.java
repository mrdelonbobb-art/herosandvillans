package com.pluralsight;

import java.util.Random;

public class SuperPerson {
    protected String name;
    protected int health;
    protected  int experience;
    protected int baseAttackPower;
    protected Random random = new Random();
    //constructor
    public SuperPerson(String name,int health,int experience) {
        this.name = name;
        this.health = health;
       this.baseAttackPower = baseAttackPower;
this.experience = 0;

    }
    public boolean isAlive(){
        if(this.health>0);{
            return true;}
    }
    //take damage
    public int takeDamage(int amountOfDamage){
        this.health -= amountOfDamage;
        if(this.health <0){
            this.health =0;
        }
;        // Attack power increases with experience and randomness
        public int attack = (amountOfDamage);
            int maxAttack = baseAttackPower + (experience * 2);
            int minAttack = baseAttackPower / 2;

            // Generate a random attack value between minAttack and maxAttack (inclusive)
            int damage = random.nextInt(maxAttack - minAttack + 1) + minAttack;

            System.out.println(name + " attacks for " + damage + " damage!");
            return damage;
        }
        // Gain experience & increase base attack power
        public void gainExperience() {
            experience++;
            baseAttackPower += 3; // Every win boosts strength
            System.out.println("LEVEL UP! " + name + " gained experience!");
            System.out.println("Base attack power increased to: " + baseAttackPower);
        }

    }

    // fight logic
    public void fight(SuperPerson opponent) {
        System.out.println("this.name + " + "is ready to fight " + opponent.name + "!");


        while (this.isAlive() && opponent.isAlive()) {
            // Attacker hits opponent
            int damage = this.attack();
            System.out.println(this.name + " attacks " + opponent.name + " for " + damage + " damage!");
            opponent.takeDamage(damage);

            // Check if opponent is defeated
            if (!opponent.isAlive()) {
                System.out.println("💀 " + opponent.name + " has been defeated!");
                this.gainExperience();
                break;
            }

            // Opponent hits back
            int counterDamage = opponent.attack();
            System.out.println(opponent.name + " counters for " + counterDamage + " damage!");
            this.takeDamage(counterDamage);

            // Check if self is defeated
            if (!this.isAlive()) {
                System.out.println( this.name + " has been defeated!");
                break;
            }

            System.out.println(this.getStatus());
            System.out.println(opponent.getStatus());
        }
    }


// Status display
    public String getStatus() {
        return name + " has " + health + " HP and " + baseAttackPower + " Attack Power.";
    }



//getters and setters

    //create super person
