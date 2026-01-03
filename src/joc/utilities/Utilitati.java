package joc.utilities;

import joc.characters.Inamic;
import java.util.Random;

public class Utilitati {
    private static final Random random = new Random();

    public static Inamic spawn_inamic(int nivel_jucator) {

        int tip = random.nextInt(4); // 0-3
        String nume;
        int viata;
        int atac;
        int xp;

        switch (tip) {
            case 0: {
                nume = "Schelete ";
                viata = 40 + nivel_jucator * 5;
                atac = 8 + nivel_jucator * 2;
                xp = 30 + nivel_jucator * 10;
                break;
            }
            case 1: {
                nume = "Cavaler ";
                viata = 80 + nivel_jucator * 10;
                atac = 15 + nivel_jucator * 3;
                xp = 50 + nivel_jucator * 15;
                break;
            }
            case 2: {
                nume = "Titan ";
                viata = 150 + nivel_jucator * 20;
                atac = 20 + nivel_jucator * 4;
                xp = 100 + nivel_jucator * 25;
                break;
            }
            case 3:{
                nume = "Minion ";
                viata = 20 + nivel_jucator * 3;
                atac = 5 + nivel_jucator * 2;
                xp = 15 + nivel_jucator * 7;
                break;
            }
            default: {
                nume = "Dragon ";
                viata = 200 + nivel_jucator * 30;
                atac = 25 + nivel_jucator * 5;
                xp = 150 + nivel_jucator * 40;
                break;
            }
        }

        System.out.println("A apărut un " + nume);
        return new Inamic(nume, viata, atac, xp);
    }
}
