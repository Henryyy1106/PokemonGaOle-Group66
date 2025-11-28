
import java.util.ArrayList;
import java.util.List;


class PokemonList {

	// Create and populate the ArrayList with 50 Pokémon names
    private static final List<PokemonAttribute> pokemonList = new ArrayList<>();
    
    static {
    	// Initialize the list with Pokémon details
    	pokemonList.add(new PokemonAttribute("Pikachu", "Electric", "", 180, 52, 45, 90, "Common"));
    	pokemonList.add(new PokemonAttribute("Charizard", "Fire", "Flying", 266, 96, 81, 100, "Rare"));
    	pokemonList.add(new PokemonAttribute("Blastoise", "Water", "", 268, 84, 102, 78, "Rare"));
    	pokemonList.add(new PokemonAttribute("Aggron", "Steel", "Rock", 250, 85, 120, 50, "Rare"));
    	pokemonList.add(new PokemonAttribute("Jigglypuff", "Normal", "Fairy", 340, 45, 22, 20, "Common"));
    	pokemonList.add(new PokemonAttribute("Meowth", "Normal", "", 190, 42, 37, 90, "Common"));
    	pokemonList.add(new PokemonAttribute("Psyduck", "Water", "", 210, 58, 49, 55, "Common"));
    	pokemonList.add(new PokemonAttribute("Snorlax", "Normal", "", 430, 87, 87, 30, "Rare"));
    	pokemonList.add(new PokemonAttribute("Gengar", "Ghost", "Poison", 230, 97, 67, 110, "Rare"));
    	pokemonList.add(new PokemonAttribute("Eevee", "Normal", "", 220, 55, 57, 55, "Common"));
    	pokemonList.add(new PokemonAttribute("Mewtwo", "Psychic", "", 322, 132, 90, 130, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Mew", "Psychic", "", 310, 100, 100, 100, "Mythical"));
    	pokemonList.add(new PokemonAttribute("Lugia", "Psychic", "Flying", 322, 90, 142, 110, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Ho-Oh", "Fire", "Flying", 322, 120, 122, 100, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Rayquaza", "Flying", "Dragon", 320, 150, 90, 95, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Greninja", "Dark", "Water", 254, 99, 69, 122, "Rare"));
    	pokemonList.add(new PokemonAttribute("Lucario", "Fighting", "Steel", 250, 112, 70, 90, "Rare"));
    	pokemonList.add(new PokemonAttribute("Garchomp", "Dragon", "Ground", 326, 105, 90, 102, "Rare"));
    	pokemonList.add(new PokemonAttribute("Umbreon", "Dark", "", 300, 62, 120, 75, "Rare"));
    	pokemonList.add(new PokemonAttribute("Sylveon", "Fairy", "", 300, 87, 97, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Gardevoir", "Psychic", "Fairy", 246, 95, 90, 80, "Rare"));
    	pokemonList.add(new PokemonAttribute("Flygon", "Ground", "Dragon", 270, 90, 80, 100, "Rare"));
    	pokemonList.add(new PokemonAttribute("Metagross", "Steel", "Psychic", 270, 115, 110, 70, "Rare"));
    	pokemonList.add(new PokemonAttribute("Latias", "Psychic", "Dragon", 270, 95, 110, 110, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Latios", "Psychic", "Dragon", 270, 110, 95, 110, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Dragonite", "Flying", "Dragon", 292, 117, 97, 80, "Rare"));
    	pokemonList.add(new PokemonAttribute("Blaziken", "Fire", "Fighting", 270, 115, 70, 80, "Rare"));
    	pokemonList.add(new PokemonAttribute("Swampert", "Water", "Ground", 310, 97, 90, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Sceptile", "Grass", "", 250, 95, 70, 120, "Rare"));
    	pokemonList.add(new PokemonAttribute("Infernape", "Fire", "Fighting", 262, 104, 71, 108, "Rare"));
    	pokemonList.add(new PokemonAttribute("Empoleon", "Water", "Steel", 278, 98, 100, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Torterra", "Grass", "Ground", 300, 92, 95, 56, "Rare"));
    	pokemonList.add(new PokemonAttribute("Luxray", "Electric", "", 270, 107, 79, 70, "Rare"));
    	pokemonList.add(new PokemonAttribute("Giratina", "Ghost", "Dragon", 410, 100, 120, 90, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Dialga", "Steel", "Dragon", 310, 135, 110, 90, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Palkia", "Water", "Dragon", 290, 135, 110, 100, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Zoroark", "Dark", "", 230, 115, 60, 105, "Rare"));
    	pokemonList.add(new PokemonAttribute("Serperior", "Grass", "", 250, 75, 95, 113, "Rare"));
    	pokemonList.add(new PokemonAttribute("Emboar", "Fire", "Fighting", 330, 111, 65, 65, "Rare"));
    	pokemonList.add(new PokemonAttribute("Samurott", "Water", "", 300, 104, 77, 70, "Rare"));
    	pokemonList.add(new PokemonAttribute("Reshiram", "Fire", "Dragon", 310, 135, 110, 90, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Zekrom", "Electric", "Dragon", 310, 135, 110, 90, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Chandelure", "Ghost", "Fire", 230, 100, 90, 80, "Rare"));
    	pokemonList.add(new PokemonAttribute("Haxorus", "Dragon", "", 262, 103, 80, 97, "Rare"));
    	pokemonList.add(new PokemonAttribute("Hydreigon", "Dark", "Dragon", 294, 115, 90, 98, "Rare"));
    	pokemonList.add(new PokemonAttribute("Volcarona", "Bug", "Fire", 280, 97, 85, 100, "Rare"));
    	pokemonList.add(new PokemonAttribute("Decidueye", "Ghost", "Grass", 266, 103, 82, 70, "Rare"));
    	pokemonList.add(new PokemonAttribute("Incineroar", "Fire", "Dark", 300, 97, 90, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Primarina", "Fairy", "Water", 270, 100, 95, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Tyranitar", "Dark", "Rock", 310, 114, 105, 61, "Rare"));
    	pokemonList.add(new PokemonAttribute("Scizor", "Bug", "Steel", 250, 92, 90, 65, "Rare"));
    	pokemonList.add(new PokemonAttribute("Ampharos", "Electric", "", 290, 90, 87, 55, "Rare"));
    	pokemonList.add(new PokemonAttribute("Togekiss", "Flying", "Fairy", 280, 70, 105, 80, "Rare"));
    	pokemonList.add(new PokemonAttribute("Heracross", "Bug", "Fighting", 270, 82, 85, 85, "Rare"));
    	pokemonList.add(new PokemonAttribute("Houndoom", "Dark", "Fire", 260, 100, 65, 95, "Rare"));
    	pokemonList.add(new PokemonAttribute("Tyrantrum", "Rock", "Dragon", 274, 94, 89, 71, "Rare"));
    	pokemonList.add(new PokemonAttribute("Goodra", "Dragon", "", 290, 105, 110, 80, "Rare"));
    	pokemonList.add(new PokemonAttribute("Noivern", "Flying", "Dragon", 280, 83, 80, 123, "Rare"));
    	pokemonList.add(new PokemonAttribute("Kommo-o", "Fighting", "Dragon", 260, 105, 115, 85, "Rare"));
    	pokemonList.add(new PokemonAttribute("Lycanroc", "Rock", "", 260, 85, 65, 112, "Rare"));
    	pokemonList.add(new PokemonAttribute("Mimikyu", "Ghost", "Fairy", 220, 70, 97, 96, "Rare"));
    	pokemonList.add(new PokemonAttribute("Toxtricity", "Poison", "Electric", 260, 106, 70, 75, "Rare"));
    	pokemonList.add(new PokemonAttribute("Corviknight", "Flying", "Steel", 306, 70, 95, 67, "Rare"));
    	pokemonList.add(new PokemonAttribute("Dragapult", "Ghost", "Dragon", 286, 110, 75, 142, "Rare"));
    	pokemonList.add(new PokemonAttribute("Rillaboom", "Grass", "", 310, 92, 80, 85, "Rare"));
    	pokemonList.add(new PokemonAttribute("Cinderace", "Fire", "", 270, 90, 75, 119, "Rare"));
    	pokemonList.add(new PokemonAttribute("Inteleon", "Water", "", 250, 105, 65, 120, "Rare"));
    	pokemonList.add(new PokemonAttribute("Zarude", "Grass", "Dark", 320, 95, 100, 105, "Rare"));
    	pokemonList.add(new PokemonAttribute("Regidrago", "Dragon", "", 510, 100, 50, 80, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Regieleki", "Electric", "", 270, 100, 50, 364, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Calyrex", "Psychic", "Ghost", 310, 125, 90, 150, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Glastrier", "Ice", "", 310, 105, 120, 30, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Spectrier", "Ghost", "", 310, 105, 70, 130, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Eternatus", "Dragon", "Poison", 390, 115, 95, 130, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Kubfu", "Fighting", "", 230, 71, 55, 72, "Rare"));
    	pokemonList.add(new PokemonAttribute("Urshifu", "Fighting", "Dark", 310, 96, 80, 97, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Zamazenta", "Fighting", "Steel", 294, 100, 140, 128, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Zacian", "Fairy", "Steel", 294, 115, 115, 148, "Legendary"));
    	pokemonList.add(new PokemonAttribute("Sirfetch'd", "Fighting", "", 234, 101, 88, 65, "Rare"));
    	pokemonList.add(new PokemonAttribute("Appletun", "Dragon", "Grass", 330, 92, 80, 30, "Rare"));
    	pokemonList.add(new PokemonAttribute("Duraludon", "Steel", "Dragon", 250, 107, 82, 85, "Rare"));
    	pokemonList.add(new PokemonAttribute("Copperajah", "Steel", "", 354, 105, 69, 30, "Rare"));
    	pokemonList.add(new PokemonAttribute("Frosmoth", "Ice", "Bug", 250, 95, 75, 65, "Rare"));
    	pokemonList.add(new PokemonAttribute("Grimmsnarl", "Dark", "Fairy", 300, 107, 70, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Hatterene", "Fairy", "Psychic", 224, 113, 99, 29, "Rare"));
    	pokemonList.add(new PokemonAttribute("Alcremie", "Fairy", "", 240, 85, 98, 64, "Rare"));
    	pokemonList.add(new PokemonAttribute("Cramorant", "Water", "Flying", 250, 85, 75, 85, "Rare"));
    	pokemonList.add(new PokemonAttribute("Polteageist", "Ghost", "", 230, 99, 89, 70, "Rare"));
    	pokemonList.add(new PokemonAttribute("Runerigus", "Ghost", "Ground", 226, 75, 125, 30, "Rare"));
    	pokemonList.add(new PokemonAttribute("Falinks", "Fighting", "", 240, 85, 80, 75, "Common"));
    	pokemonList.add(new PokemonAttribute("Indeedee", "Psychic", "Normal", 230, 85, 75, 95, "Rare"));
    	pokemonList.add(new PokemonAttribute("Morpeko", "Electric", "Dark", 226, 82, 58, 97, "Common"));
    	pokemonList.add(new PokemonAttribute("Dracozolt", "Electric", "Dragon", 290, 90, 80, 75, "Rare"));
    	pokemonList.add(new PokemonAttribute("Arctozolt", "Electric", "Ice", 290, 95, 85, 55, "Rare"));
    	pokemonList.add(new PokemonAttribute("Dracovish", "Water", "Dragon", 290, 80, 90, 75, "Rare"));
    	pokemonList.add(new PokemonAttribute("Arctovish", "Water", "Ice", 290, 85, 95, 55, "Rare"));
    	pokemonList.add(new PokemonAttribute("Eldegoss", "Grass", "", 230, 65, 105, 60, "Rare"));
    	pokemonList.add(new PokemonAttribute("Drednaw", "Water", "Rock", 290, 81, 79, 74, "Rare"));
    	pokemonList.add(new PokemonAttribute("Yamper", "Electric", "", 228, 42, 50, 26, "Common"));
    	pokemonList.add(new PokemonAttribute("Boltund", "Electic", "", 248, 90, 60, 121, "Rare"));
    	pokemonList.add(new PokemonAttribute("Cufant", "Steel", "", 254, 60, 49, 40, "Common"));
    	pokemonList.add(new PokemonAttribute("Milcery", "Fairy", "", 200, 45, 50, 34, "Common"));
    	pokemonList.add(new PokemonAttribute("Pincurchin", "Electric", "", 206, 96, 90, 15, "Common"));
    	pokemonList.add(new PokemonAttribute("Snom", "Ice", "Bug", 170, 35, 32, 20, "Common"));
    	pokemonList.add(new PokemonAttribute("Stonjourner", "Rock", "", 310, 72, 77, 70, "Rare"));
        
    }
    
    public static List<PokemonAttribute> getPokemonList() {
        return pokemonList;
    }
}
   