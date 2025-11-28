import javax.swing.*;

public class HpBar {
    private JProgressBar playerBar1;
    private JProgressBar playerBar2;
    private JProgressBar computerBar1;
    private JProgressBar computerBar2;

    public HpBar(PokemonAttribute chosenPokemon, PokemonAttribute chosenPokemon2, PokemonAttribute wildPokemon1, PokemonAttribute wildPokemon2) {
        playerBar1 = new JProgressBar(0, chosenPokemon.getHealth());
        playerBar1.setValue(chosenPokemon.getHealth());
        playerBar1.setStringPainted(true);
        playerBar1.setBounds(70, 280, 220, 18);

        playerBar2 = new JProgressBar(0, chosenPokemon2.getHealth());
        playerBar2.setValue(chosenPokemon2.getHealth());
        playerBar2.setStringPainted(true);
        playerBar2.setBounds(70, 300, 220, 18);

        computerBar1 = new JProgressBar(0, wildPokemon1.getHealth());
        computerBar1.setValue(wildPokemon1.getHealth());
        computerBar1.setStringPainted(true);
        computerBar1.setBounds(550, 20, 220, 18);

        computerBar2 = new JProgressBar(0, wildPokemon2.getHealth());
        computerBar2.setValue(wildPokemon2.getHealth());
        computerBar2.setStringPainted(true);
        computerBar2.setBounds(550, 40, 220, 18);
        
        
        
        
    }

    public JProgressBar getPlayerBar1() {
        return playerBar1;
    }

    public JProgressBar getPlayerBar2() {
        return playerBar2;
    }

    public JProgressBar getComputerBar1() {
        return computerBar1;
    }

    public JProgressBar getComputerBar2() {
        return computerBar2;
    }

    public void updateHealthBars(PokemonAttribute chosenPokemon, PokemonAttribute chosenPokemon2, PokemonAttribute wildPokemon1, PokemonAttribute wildPokemon2) {
        playerBar1.setValue(chosenPokemon.getHealth());
        playerBar2.setValue(chosenPokemon2.getHealth());
        computerBar1.setValue(wildPokemon1.getHealth());
        computerBar2.setValue(wildPokemon2.getHealth());
    }
}
