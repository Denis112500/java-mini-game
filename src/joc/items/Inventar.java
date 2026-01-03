package joc.items;
import java.util.ArrayList;
import java.util.List;
import joc.characters.Erou;

public class Inventar {

    private List<Item> items;

    public Inventar() {
        items = new ArrayList<>();
    }

    public void add_item(Item item){
        items.add(item);
        System.out.println(item.get_name() + "a fost adaugat in inventar ");
    }

    public void remove_item(Item item) {
        items.remove(item);
        System.out.println(item.get_name() + "a fost scos din inventar ");
    }

    public void show_invetory(){
        System.out.println("   Inventar    ");
        if(items.isEmpty()){
            System.out.println("Nu ai nimic in inventar ");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.println(items.get(i));
        }
    }

    public Item find_item(String name){
        for (int j = 0; j < items.size(); j++) {
            Item i = items.get(j);
            if (i.get_name().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return null;
    }

    public List<Item> get_items() {
        return items;
    }

}
