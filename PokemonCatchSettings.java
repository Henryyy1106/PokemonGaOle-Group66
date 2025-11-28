
public class PokemonCatchSettings {
	private double chance;
    private String ball;
    private String pokemon;

    public PokemonCatchSettings(double chance, String ball, String pokemon) {
        this.chance = chance;
        this.ball = ball;
        this.pokemon = pokemon;
    }

    public double getChance() {
        return chance;
    }

    public String getBall() {
        return ball;
    }

    public String getPokemon() {
        return pokemon;
    }

}
