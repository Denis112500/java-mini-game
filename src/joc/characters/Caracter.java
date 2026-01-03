package joc.characters;

public abstract class Caracter {

    protected String name;
    protected int health;
    protected int attack_power;

    public Caracter(String name, int health, int attack_power){
        this.name = name;
        this.health = health;
        this.attack_power = attack_power;
    }
    public void takeDamage(int damage){

        health -= damage;
        if(health < 0){
            health  = 0;
            System.out.println(" RIP ");
        }
    }
    public void attack(Caracter target) {
        System.out.println(name + "ataca " + " "+ target.name + "pentru " + attack_power + " HP ");
        target.takeDamage(attack_power);
    }

    public boolean is_alive(){
        return health > 0;
    }

    public String get_name(){
        return name;
    }

    public int get_health(){
        return health;
    }

    public void set_health(int health) {
        this.health = health;
    }

    public int get_atac(){
        return attack_power;
    }

    public void set_atac(int new_attack_power){
        this.attack_power = new_attack_power;
    }

    @Override
    public String toString(){
        return String.format(" %s - HP: %d, Atac: %d ", name , health , attack_power);
    }
}
