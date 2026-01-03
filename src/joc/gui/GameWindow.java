package joc.gui;

import joc.characters.Erou;
import joc.characters.Inamic;
import joc.items.Item;
import joc.utilities.Utilitati;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import java.awt.*;
import java.util.List;


public class GameWindow extends JFrame {

    private Erou erou;
    private JTextArea textArea;
    private JProgressBar health_bar;
    private JLabel health_label;
    private JProgressBar enemy_health_bar;
    private JLabel enemy_health_label;



    public GameWindow(){
        setTitle("Titlu");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(25, 20, 15));

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setOpaque(true);
        textArea.setBackground(new Color(30, 25, 20));
        textArea.setForeground(new Color(240, 210, 150));
        textArea.setFont(new Font("Georgia", Font.ITALIC, 15));
        textArea.setBorder(BorderFactory.createLineBorder(new Color(160, 120, 60), 2));

        add(new JScrollPane(textArea), BorderLayout.CENTER);


        health_label = new JLabel("Health 0/0");
        health_label.setFont(new Font("Georgia", Font.BOLD, 15));
        health_label.setHorizontalAlignment(SwingConstants.CENTER);
        health_label.setForeground(new Color(255, 230, 180));

        health_bar = new JProgressBar(0, 100);
        health_bar.setForeground(new Color(255, 60, 60));
        health_bar.setBackground(new Color(50, 20, 20));
        health_bar.setBorder(BorderFactory.createLineBorder(new Color(200, 150, 80), 2));
        health_bar.setFont(new Font("Georgia", Font.BOLD, 13));
        health_bar.setStringPainted(true);
        health_bar.setString("Viața");

        enemy_health_label = new JLabel("Inamic: -");
        enemy_health_label.setFont(new Font("Georgia", Font.BOLD, 15));
        enemy_health_label.setHorizontalAlignment(SwingConstants.CENTER);
        enemy_health_label.setForeground(new Color(200, 180, 255));

        enemy_health_bar = new JProgressBar(0, 100);
        enemy_health_bar.setValue(0);
        enemy_health_bar.setStringPainted(true);
        enemy_health_bar.setForeground(new Color(140, 70, 255));
        enemy_health_bar.setBackground(new Color(40, 20, 60));
        enemy_health_bar.setBorder(BorderFactory.createLineBorder(new Color(180, 120, 200), 2));
        enemy_health_bar.setFont(new Font("Georgia", Font.BOLD, 13));
        enemy_health_bar.setString("Inamic");
        enemy_health_bar.setVisible(false);



        JPanel health_panel = new JPanel(new GridLayout(2 , 1));
        health_panel.add(health_label, BorderLayout.NORTH);
        JPanel hero_panel = new JPanel(new BorderLayout());
        hero_panel.add(health_label, BorderLayout.NORTH);
        hero_panel.add(health_bar, BorderLayout.CENTER);

        JPanel enemy_panel = new JPanel(new BorderLayout());
        enemy_panel.add(enemy_health_label, BorderLayout.NORTH);
        enemy_panel.add(enemy_health_bar, BorderLayout.CENTER);

        health_panel.add(hero_panel);
        health_panel.add(enemy_panel);

        add(health_panel, BorderLayout.NORTH);


        JPanel button_panel =  new JPanel();
        JButton btn_create_erou = makeButton("Creeaza erou");
        JButton btn_fight = makeButton("Lupta inamic");
        JButton btn_inventar = makeButton("Afiseaza inventar");
        JButton btn_foloseste_item = makeButton(" Foloseste item");
        JButton btn_exit = makeButton("Iesire");


        button_panel.add(btn_create_erou);
        button_panel.add(btn_fight);
        button_panel.add(btn_inventar);
        button_panel.add(btn_foloseste_item);
        button_panel.add(btn_exit);

        add(button_panel, BorderLayout.SOUTH);

        btn_create_erou.addActionListener(e -> creaza_erou());
        btn_fight.addActionListener(e -> lupta_inamic());
        btn_inventar.addActionListener(e -> afiseaza_inventar());
        btn_foloseste_item.addActionListener(e -> foloseste_item());
        btn_exit.addActionListener(e -> System.exit(0));

        playMusic("src/resources/music_fixed.wav", true);

        setVisible(true);
    }

    private Clip clip;

    private void playMusic(String filePath, boolean loop) {
        try {
            File file = new File(filePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Eroare " + e.getMessage());
        }
    }

    private JButton makeButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(new Color(250, 230, 180));
        btn.setBackground(new Color(60, 40, 20));
        btn.setFont(new Font("Georgia", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createLineBorder(new Color(180, 120, 60), 2));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(100, 70, 40));
                btn.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 100), 2));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(60, 40, 20));
                btn.setBorder(BorderFactory.createLineBorder(new Color(180, 120, 60), 2));
            }
        });
        return btn;
    }

    private void creaza_erou(){
        String name = JOptionPane.showInputDialog(this, "Numeste eroul");
        if(name == null ||  name.trim().isEmpty()){
            return;
        }
        erou = new Erou(name, 100 , 15);
        update_health_bar();
        textArea.append("Erou creat: " + erou + "\n");
    }

    private void update_health_bar(){
        if(erou == null){
            health_bar.setValue(0);
            health_label.setText("Health 0/0");
            return;
        }
        int hp = erou.get_health();
        int max_hp = 100;
        int percentage = (int) ((hp * 100.0f) / max_hp);

        health_bar.setMaximum(max_hp);
        health_bar.setValue(hp);
        health_label.setText("Hp Erou: " + hp + " / " + max_hp);
    }

    private void lupta_inamic(){
        if(erou == null){
            JOptionPane.showMessageDialog(this, "Eroare: Eroul nu a fost creat ");
            return;
        }
        Inamic inamic = Utilitati.spawn_inamic(erou.get_level());
        textArea.append("A aparut un: " + inamic + "\n");
        enemy_health_bar.setVisible(true);
        enemy_health_bar.setMaximum(inamic.get_health());
        enemy_health_bar.setValue(inamic.get_health());
        enemy_health_label.setText("Inamic: " + inamic.get_name());


        while (erou.is_alive() && inamic.is_alive()){
            String[] options = {
                    "Ataca",
                    "Fugi"
            };
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Ce vrei sa faci?",
                    "Lupta",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );
            if(choice == 0){
                erou.attack(inamic);
                enemy_health_bar.setValue(Math.max(inamic.get_health(), 0));
                update_health_bar();
                textArea.append(erou.get_name() + " ataca " + inamic.get_name() + "\n");
                if(inamic.is_alive()){
                    inamic.attack(erou);
                    update_health_bar();
                    textArea.append(inamic.get_name() + " Ataca " + "\n");
                }
                else {
                    textArea.append("Ai invins inamicul \n");
                    erou.gain_experience(inamic.get_reward_XP());
                    Item loot = inamic.drop_loot();
                    if (loot != null) {
                        erou.get_inventory().add_item(loot);
                        textArea.append("Ai obtinut: " + loot + "\n");
                    }
                }
            }
            else{
                textArea.append("Fugarule! \n");
                break;
            }
            if(!erou.is_alive()){
                textArea.append("Aici zace " + erou.get_name() + "\n");

                int alegere = JOptionPane.showOptionDialog(
                        this,
                        "Aici zace "+ erou.get_name()+ "\nTry again?",
                        "Game Over",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.ERROR_MESSAGE,
                        null,
                        new Object[]{"Retry", "Exit"},
                        "Retry"
                );


                erou = null;
            }
        }
    }

    private void afiseaza_inventar(){
        if(erou == null){
            JOptionPane.showMessageDialog(this, "Eroare: Eroul nu a fost creat ");
            return;
        }
        StringBuilder inv = new StringBuilder();
        for(Item i : erou.get_inventory().get_items()) {
            inv.append(i).append("\n");
        }
        JOptionPane.showMessageDialog(this, inv.length() == 0 ? " Inventarul este gol" : inv.toString(), "Inventar", JOptionPane.INFORMATION_MESSAGE);
    }

    private void foloseste_item(){
        if(erou == null){
            JOptionPane.showMessageDialog(this, "Eroare: Eroul nu a fost creat ");
            return;
        }
        List<Item> items = erou.get_inventory().get_items();
        if(items.isEmpty()){
            JOptionPane.showMessageDialog(this, "Inventarul este gol");
            return;
        }
        Object[] optiuni = items.toArray();
        Item selectat = (Item) JOptionPane.showInputDialog(
                this,
                "Alege un item de folosit",
                "Foleseste item",
                JOptionPane.PLAIN_MESSAGE,
                null,
                optiuni,
                optiuni[0]
        );
        if(selectat == null){
            return;
        }
        selectat.use(erou);
        update_health_bar();
        textArea.append(erou.get_name() +  "A folosit " + selectat.get_name() + "\n" );

        if(selectat.get_type().equalsIgnoreCase("potion") || selectat.get_type().equalsIgnoreCase("power")){
            erou.get_inventory().remove_item(selectat);
        }

    }

    public static void main(String [] args){
        SwingUtilities.invokeLater(GameWindow::new);
    }
}



