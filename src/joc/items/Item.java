package joc.items;

import joc.characters.Erou;

public class Item {

    private String name;
    private String type;
    private int value;

    public Item(String name, String type, int value){
        this.name = name;
        this.type = type;
        this.value = value;
    }

    public String get_name(){
        return name;
    }

    public String get_type(){
        return type;
    }

    public int get_value(){
        return value;
    }


    public void use(Erou erou){

        switch(type.toLowerCase()) {

            case "potion": {
                System.out.println(erou.get_name() + "foloseste " + name + "si  primeste " + value + "HP ");
                erou.set_health(erou.get_health() + value);
                break;
            }
            case "weapon": {
                System.out.println(erou.get_name() + "echipeaza " + name + "si creste attack power cu " + value);
                erou.set_atac(erou.get_atac() + value);
                break;
            }
            case "power": {
                System.out.println(erou.get_name() + "activeaza " + name + "atacul creste temporar cu " + value);
                erou.set_atac(erou.get_atac() + value);
                break;
            }
            case "shield": {
                System.out.print(erou.get_name() + "foloseste " + name + "si primeste protectie " + value + "HP" );
                erou.set_health(erou.get_health() + value / 2);
                break;
            }

            default: {
                System.out.print("Item necuconscut");
            }
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Item item = (Item) obj;
        return name.equalsIgnoreCase(item.name)
                && type.equalsIgnoreCase(item.type)
                && value == item.value;
    }

    @Override
    public int hashCode() {
        return (name + type + value).toLowerCase().hashCode();
    }

    @Override
    public String toString(){
        return String.format(" %s [%s] (val: %d) ", name, type, value);
    }
}
