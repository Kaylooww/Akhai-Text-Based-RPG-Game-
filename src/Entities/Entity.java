package Entities;

import StatusEffects.StatusEffect;

import java.util.*;

public abstract class Entity {
    protected String name;
    protected int health;
    protected int shield;
    protected int physicalDamage;
    protected int magicDamage;
    protected int defense;
    protected double resistance;
    protected int speed;
    protected double evasiveness;
    protected List<StatusEffect> statusEffects = new ArrayList<>();

    protected int maxHealth;
    protected double maxEvasiveness;

    public Entity(String name, int health, int physicalDamage, int magicDamage, int defense, double resistance, int speed) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.physicalDamage = physicalDamage;
        this.magicDamage = magicDamage;
        this.defense = defense;
        this.resistance = resistance;
        this.speed = speed;
    }

    // Abstract attack method for player to use
    public abstract int attack();

    public int takeDamage(double damage, int defense, double resistance) {

        double actualDamage = damage * (1 - resistance) - defense;
        if (actualDamage < 1) actualDamage = 1;

        health -= (int) actualDamage;

        return (int) actualDamage;
    }

    public void addStatusEffect(StatusEffect statusEffect) {
        statusEffects.add(statusEffect);
    }
    public void checkStatusEffect(){
        for(int i = 0; i < statusEffects.size(); i++){
            statusEffects.get(i).onTurnStart(this);
            statusEffects.get(i).onTurnEnd(this);
        }
    }

    public void setHealth(int health) {this.health = health;}
    public void setShield(int shield) {this.shield = shield;}
    public void setPhysicalDamage(int physicalDamage) {this.physicalDamage = physicalDamage;}
    public void setMagicDamage(int magicDamage) {this.magicDamage = magicDamage;}
    public void setSpeed(int speed) {this.speed = speed;}
    public void setEvasiveness(double evasiveness) {
        this.evasiveness = evasiveness;
    }

    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getMaxHealth() {
        return maxHealth;
    }
    public int getPhysicalDamage(){
        return physicalDamage;
    }
    public int getMagicDamage(){
        return magicDamage;
    }
    public int getDefense(){
        return defense;
    }
    public double getResistance(){
        return resistance;
    }
    public int getSpeed(){
        return speed;
    }
    public double getEvasiveness(){
        return evasiveness;
    }
    public double getMaxEvasiveness(){
        return maxEvasiveness;
    }
    public List<StatusEffect> getStatusEffects() {
        return statusEffects;
    }
}