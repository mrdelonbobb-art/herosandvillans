package com.pluralsight;
import java.util.Random;

public class ShowdownApp {
    public static void main(String[] args) {

                SuperHero hero = new SuperHero("Holy Knight", 101, 25);
                SuperVillan villain = new SuperVillan("Demon",101,10) ;

                System.out.println("SQUABBLE TO THE DEATH!!");
                System.out.println(hero.getName() + " vs " + villain.getName());

                // Fight loop
                while (hero.isAlive() && villain.isAlive()) {
                    // Hero attacks first
                    int heroDamage = hero.attack();
                    villain.takeDamage(heroDamage);
                    System.out.println(hero.getName() + " attacks for " + heroDamage + " damage!");
                    System.out.println(villain.getName() + " has " + villain.getHealth() + " health left.\n");

                    // Check if villain is defeated
                    if (!villain.isAlive()) break;

                    // Villain attacks back
                    int villainDamage = villain.attack();
                    hero.takeDamage(villainDamage);
                    System.out.println(villain.getName() + " strikes back for " + villainDamage + " damage!");
                    System.out.println(hero.getName() + " has " + hero.getHealth() + " health left.\n");

                    try {
                        Thread.sleep(1000); // short pause for dramatic effect
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // Print the winner
                System.out.println("---------------------------------");
                if (hero.isAlive()) {
                    System.out.println("🏆 " + hero.getName() + " wins the battle!");
                } else {
                    System.out.println("💀 " + villain.getName() + " is victorious!");
                }
            }
        }



}
