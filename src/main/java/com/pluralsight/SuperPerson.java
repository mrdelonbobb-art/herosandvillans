package com.pluralsight;

public class SuperPerson {
    protected String name;
    protected int health;
    protected  int experience;
    //constructor
    public SuperPerson(String name,int health) {
        this.name = name;
        this.health = health;

    }
    public boolean isAlive(){
        if(this.health>0);{
            return true;}
    }
    //take damage
    public void takeDamage(int amountOfDamage){
        this.health -= amountOfDamage;
        if(this.health <0){
            this.health =0;
        }

    }
//getters and setters
    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
    //fight super person
    void fight(SuperPerson Opponent){
        System.out.println(this.getName() + "is ready to fight: "+ getName());
    }

    public String getStatus(){
        return this.name + "has" + this.health;
    }

    //create super person
    SuperPerson Delon = new SuperPerson("Delon",100);
    SuperPerson Eric = new SuperPerson("Eric ",100);



}
