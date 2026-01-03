package joc.characters;

import joc.items.Inventar;

public class Erou extends Caracter {
    private int level;
    private int experience;
    private Inventar inventar;

    public Erou(String name, int health, int attack_power) {
        super(name, health, attack_power);
        this.level =1;
        this.experience = 0;
        this.inventar = new Inventar();
    }

    public void gain_experience(int amount){
        System.out.println(name + " A primit " + amount + " XP " );
        experience += amount;

        while(experience >= required_XP_for_next_level()){
            experience -= required_XP_for_next_level();
            levelUP();
        }
    }
    private int required_XP_for_next_level(){
        return level * 50;
    }

    private void levelUP(){
        level++;
        attack_power += 5;
        health +=20;
        System.out.println(name + "A ajuns la nivelul " + level);
    }

    public Inventar get_inventory(){
        return inventar;
    }
    public int get_level(){
        return level;
    }

    @Override
    public String toString(){
        return String.format("%s - Nivel: %d, HP: %d, Atac: %d, XP: %d/%d", name, level, health, attack_power, experience, required_XP_for_next_level());
    }
}
