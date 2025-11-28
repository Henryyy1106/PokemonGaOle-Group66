import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import javax.swing.*;

public class PokemonBattle extends JFrame {
    private PokemonAttribute chosenPokemon;
    private PokemonAttribute chosenPokemon2;
    private PokemonAttribute wildPokemon1;
    private PokemonAttribute wildPokemon2;
    private HpBar hpBar;
    private JLabel turnLabel;
    private Scanner input;
    private int score;

    public PokemonBattle(PokemonAttribute chosenPokemon, PokemonAttribute chosenPokemon2, PokemonAttribute wildPokemon1, PokemonAttribute wildPokemon2) {
        this.chosenPokemon = chosenPokemon;
        this.chosenPokemon2 = chosenPokemon2;
        this.wildPokemon1 = wildPokemon1;
        this.wildPokemon2 = wildPokemon2;
        this.score = 100; // Initial score
    }

    public void startBattle(Scanner input) {
        this.input = input;
        launch();

        while (chosenPokemon.getHealth() > 0 && chosenPokemon2.getHealth() > 0 &&
               wildPokemon1.getHealth() > 0 && wildPokemon2.getHealth() > 0) {
            PokemonGameUIDesign.typeText("Press 'Enter' to continue", 30);
            String userInput = input.nextLine();
            if (chosenPokemon.getHealth() > 0 && chosenPokemon2.getHealth() > 0 &&
                wildPokemon1.getHealth() > 0 && wildPokemon2.getHealth() > 0) {
                JOptionPane.showMessageDialog(null, "Please wait until the battle ends before pressing Enter again.");
            }
        }
    }

    public void launch() {
        this.setVisible(true);
        this.setSize(820, 370);
        this.setLocationRelativeTo(null);
        this.setTitle("StartUrBattle");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(820, 370));
        this.setContentPane(layeredPane);

        JLabel background = new JLabel(new ImageIcon(gameUtils.bdImg));
        background.setBounds(0, 0, 820, 370);
        layeredPane.add(background, Integer.valueOf(0));

        JLabel wildPokemon = new JLabel(new ImageIcon(gameUtils.wildPokemon));
        wildPokemon.setBounds(430, -50, gameUtils.wildPokemon.getWidth(null), gameUtils.wildPokemon.getHeight(null));
        layeredPane.add(wildPokemon, Integer.valueOf(1));

        JLabel userPokemon = new JLabel(new ImageIcon(gameUtils.userPokemon));
        userPokemon.setBounds(-120, -105, gameUtils.userPokemon.getWidth(null), gameUtils.userPokemon.getHeight(null));
        layeredPane.add(userPokemon, Integer.valueOf(1));

        JLabel playerName1 = new JLabel(chosenPokemon.getName());
        playerName1.setFont(new Font(null, Font.BOLD, 14));
        playerName1.setForeground(Color.WHITE);
        playerName1.setBounds(70, 260, 220, 20);
        layeredPane.add(playerName1, Integer.valueOf(1));

        JLabel playerName2 = new JLabel(chosenPokemon2.getName());
        playerName2.setFont(new Font(null, Font.BOLD, 14));
        playerName2.setForeground(Color.WHITE);
        playerName2.setBounds(70, 320, 220, 20);
        layeredPane.add(playerName2, Integer.valueOf(1));

        JLabel wildName1 = new JLabel(wildPokemon1.getName());
        wildName1.setFont(new Font(null, Font.BOLD, 14));
        wildName1.setForeground(Color.WHITE);
        wildName1.setBounds(550, 0, 220, 20);
        layeredPane.add(wildName1, Integer.valueOf(1));

        JLabel wildName2 = new JLabel(wildPokemon2.getName());
        wildName2.setFont(new Font(null, Font.BOLD, 14));
        wildName2.setForeground(Color.WHITE);
        wildName2.setBounds(550, 60, 220, 20);
        layeredPane.add(wildName2, Integer.valueOf(1));

        JButton attackButton = new JButton(new ImageIcon(gameUtils.attackButton));
        attackButton.setBounds(150, -60, gameUtils.attackButton.getWidth(null), gameUtils.attackButton.getHeight(null));
        attackButton.setContentAreaFilled(false);
        attackButton.setBorderPainted(false);
        attackButton.setBorder(null);
        layeredPane.add(attackButton, Integer.valueOf(1));

        turnLabel = new JLabel("         Press the attack button to attack");
        turnLabel.setFont(new Font(null, Font.BOLD, 20));
        turnLabel.setForeground(Color.WHITE);
        turnLabel.setBounds(180, 50, 620, 30);
        layeredPane.add(turnLabel, Integer.valueOf(1));

        hpBar = new HpBar(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);

        JProgressBar playerBar1 = hpBar.getPlayerBar1();
        layeredPane.add(playerBar1, Integer.valueOf(1));

        JProgressBar playerBar2 = hpBar.getPlayerBar2();
        layeredPane.add(playerBar2, Integer.valueOf(1));

        JProgressBar computerBar1 = hpBar.getComputerBar1();
        layeredPane.add(computerBar1, Integer.valueOf(1));

        JProgressBar computerBar2 = hpBar.getComputerBar2();
        layeredPane.add(computerBar2, Integer.valueOf(1));

        hpBar.updateHealthBars(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);

        attackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                executeBattleRound();
            }
        });
    }

    private void executeBattleRound() {
        int damage;

        // Player's first chosen Pokémon attacks both wild Pokémon
        damage = chosenPokemon.calculateDamage(wildPokemon1);
        wildPokemon1.takeDamage(damage);
        damage = chosenPokemon.calculateDamage(wildPokemon2);
        wildPokemon2.takeDamage(damage);

        // Update health bars
        hpBar.updateHealthBars(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);

        // Check if wild Pokémon are defeated
        if (wildPokemon1.getHealth() <= 0 && wildPokemon2.getHealth() <= 0) {
            this.setVisible(false);
            this.dispose();
            System.out.println("You Won!! " + chosenPokemon.getName() + " and " + chosenPokemon2.getName() + " defeated " + wildPokemon1.getName() + " and " + wildPokemon2.getName() + "!");
            saveScoreToFile(score);
            displayTopScores();
            return;
        }

        turnLabel.setText("   ");

        // Wild Pokémon's turn
        JOptionPane.showMessageDialog(null, "Wild Pokémon1's turn");
        damage = wildPokemon1.calculateDamage(chosenPokemon);
        chosenPokemon.takeDamage(damage);
        damage = wildPokemon1.calculateDamage(chosenPokemon2);
        chosenPokemon2.takeDamage(damage);

        // Update health bars
        hpBar.updateHealthBars(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);

        if (chosenPokemon.getHealth() <= 0 && chosenPokemon2.getHealth() <= 0) {
            this.setVisible(false);
            this.dispose();
            System.out.println("You Lose!! " + chosenPokemon.getName() + " and " + chosenPokemon2.getName() + " were defeated by " + wildPokemon1.getName() + " and " + wildPokemon2.getName() + "!");
            score -= 5; // Decrease score if the player loses
            saveScoreToFile(score);
            displayTopScores();
            return;
        }

        turnLabel.setText("Your Turn. Press the attack button to attack");

        // Player's second chosen Pokémon attacks both wild Pokémon
        damage = chosenPokemon2.calculateDamage(wildPokemon1);
        wildPokemon1.takeDamage(damage);
        damage = chosenPokemon2.calculateDamage(wildPokemon2);
        wildPokemon2.takeDamage(damage);

        // Update health bars
        hpBar.updateHealthBars(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);

        if (wildPokemon1.getHealth() <= 0 && wildPokemon2.getHealth() <= 0) {
            this.setVisible(false);
            this.dispose();
            System.out.println("You Won!! " + chosenPokemon.getName() + " and " + chosenPokemon2.getName() + " defeated " + wildPokemon1.getName() + " and " + wildPokemon2.getName() + "!");
            saveScoreToFile(score);
            displayTopScores();
            return;
        }

        JOptionPane.showMessageDialog(null, "Wild Pokémon2's turn");
        damage = wildPokemon2.calculateDamage(chosenPokemon);
        chosenPokemon.takeDamage(damage);
        damage = wildPokemon2.calculateDamage(chosenPokemon2);
        chosenPokemon2.takeDamage(damage);

        // Update health bars
        hpBar.updateHealthBars(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);

        if (chosenPokemon.getHealth() <= 0 && chosenPokemon2.getHealth() <= 0) {
            this.setVisible(false);
            this.dispose();
            System.out.println("You Lose!! " + chosenPokemon.getName() + " and " + chosenPokemon2.getName() + " were defeated by " + wildPokemon1.getName() + " and " + wildPokemon2.getName() + "!");
            score -= 5; // Decrease score if the player loses
            saveScoreToFile(score);
            displayTopScores();
            System.exit(0); // Exit the program
        }

        turnLabel.setText("Your Turn. Press the attack button to attack");
    }

    private void saveScoreToFile(int newScore) {
        List<Integer> scores = readScoresFromFile();
        scores.add(newScore);
        Collections.sort(scores, Collections.reverseOrder());

        // Keep only top 5 scores
        if (scores.size() > 5) {
            scores = scores.subList(0, 5);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("top_scores.txt"))) {
            for (int score : scores) {
                writer.write(String.valueOf(score));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Integer> readScoresFromFile() {
        List<Integer> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("top_scores.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    scores.add(Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    // Skip lines that are not integers
                }
            }
        } catch (IOException e) {
            // File might not exist yet, which is okay
        }
        return scores;
    }

    private void displayTopScores() {
        List<Integer> scores = readScoresFromFile();
        StringBuilder sb = new StringBuilder("Top Scores:\n");
        for (int i = 0; i < scores.size(); i++) {
            sb.append((i + 1)).append(". Score: ").append(scores.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Top Scores", JOptionPane.INFORMATION_MESSAGE);
    }
}
