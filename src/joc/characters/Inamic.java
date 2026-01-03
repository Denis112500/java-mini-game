package joc.characters;
import joc.items.Item;
import java.util.Random;

public class Inamic extends Caracter {

    private int rewardXP;

    public Inamic(String name, int health, int attack_power, int rewardXP) {
        super(name, health, attack_power);
        this.rewardXP = rewardXP;
    }

    public int get_reward_XP(){
        return rewardXP;
    }
    public void set_reward_XP(int rewardXP){
        this.rewardXP = rewardXP;
    }

    public Item drop_loot(){

        Random r= new Random();
        if(r.nextInt(100) < 70){
            Item [] loot_posibil = {
              new Item ("Potiune mica", "potion", 25),
              new Item ("Sabie de fier", "weapon", 10),
              new Item ("Sabie de foc", "power" , 15),
              new Item ("Scut de lemn", "shield", 20)
            };

            Item loot = loot_posibil[r.nextInt(loot_posibil.length)];
            System.out.print("Inamicul a dropat: " + loot + " :) ");
            return loot;
        }
        else {
            System.out.println("Inamic nu a droppat nimic :( ");
            return null;
        }
    }

    @Override
    public String toString(){
        return String.format("%s (Inamic) - HP: %d, Atac: %d, XP: , %d",name , health, attack_power , rewardXP);
    }
}
