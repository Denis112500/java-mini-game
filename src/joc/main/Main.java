/*package joc.main;

import joc.characters.Erou;
import joc.characters.Inamic;
import joc.utilities.Utilitati;
import joc.items.Item;
import java.util.Scanner;

public class Main{
    private static Scanner scanner = new Scanner(System.in);
    private static Erou erou = null;

    private static void creaza_erou(){
        System.out.println("Nume erou ");
        String name = scanner.nextLine();
        erou = new Erou(name , 100 , 15);
        System.out.println("EROU CREAT "+ erou);
    }

    private static void lupta_inamic(){
        if(erou == null){
            System.out.println("Caracterul nu a fost creat ");
        }
        Inamic inamic = Utilitati.spawn_inamic(erou.get_level());
        System.out.println("Inamic aparut " + inamic);

        while(erou.is_alive() && inamic.is_alive()){
            System.out.println("==== STATUS ====");
            System.out.println(erou);
            System.out.println(inamic);
            System.out.println("1. Ataca ");
            System.out.println("2. Fugi ");
            System.out.println("Alege: ");

            String choice = scanner.nextLine();
            if(choice.equals("1")) {
                erou.attack(inamic);
                if (inamic.is_alive()) {
                    inamic.attack(erou);
                } else {
                    System.out.println("Ai omorat inamicul ");
                    erou.gain_experience(inamic.get_reward_XP());
                    Item loot = inamic.drop_loot();
                    if (loot != null) {
                        System.out.println("Loot dropat " + loot);
                        erou.get_inventory().add_item(loot);
                    }
                }
            }
            else{
                System.out.println("Fugarule ");
                break;
            }
        }
        if(!erou.is_alive()){
            System.out.println("Aici zace " + erou.get_name());
            erou = null;
        }
    }
    private static void arata_inventar(){
        if(erou == null) {
            System.out.println("Creeaza eroul inainte ");
        }
        erou.get_inventory().show_invetory();
    }

    private static void foloseste_item(){
        if(erou == null) {
            System.out.println("Creeaza eroul inainte ");
        }
        erou.get_inventory().show_invetory();
        System.out.print("Numele itemului: ");
        String name = scanner.nextLine();
        Item item = erou.get_inventory().find_item(name);
        if(item == null){
            System.out.println("Item inexistent ");
            return;
        }
        item.use(erou);
        erou.get_inventory().remove_item(item);
    }

    public static void main(String[] args){

        while(true){
            System.out.println("----- CALATORUL -----");
            System.out.println("1. Creeaza erou ");
            System.out.println("2. Lupta Inamic");
            System.out.println("3. Inventar ");
            System.out.println("4. Foloseste item ");
            System.out.println("5. Iesire ");
            System.out.print(" Alege optiune ");

            String optiune = scanner.nextLine();
            switch (optiune){
                case"1": creaza_erou();
                    break;

                case"2": lupta_inamic();
                    break;

                case"3": arata_inventar();
                    break;

                case"4": foloseste_item();
                    break;

                case"5": System.out.println("Te-ai plictisit? ");
                    System.exit(0);
                    break;
                default: System.out.println("Invalid ");
            }
            System.out.println();
        }
    }
}*/