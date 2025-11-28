import java.util.List;

public class PokemonGameUIDesign {
	
	// Typing effect method
    public static void typeText(String text, int delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delay);
            } 
            
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println(); // Move to the next line after printing the text
        
    }
    
    
    
    
    
    
    // Method to print a list with a border
    public static void printWithBorder(List<PokemonAttribute> list) {
        int maxLength = 0;

        for (PokemonAttribute pokemon : list) {
            if (pokemon.getName().length() > maxLength) {
                maxLength = pokemon.getName().length();
            }
        }

        String border = "+" + "-".repeat(maxLength + 5) + "+";
        System.out.println(border);

        for (int i = 0; i < list.size(); i++) {
            PokemonAttribute pokemon = list.get(i);
            System.out.printf("| %d. %-"+maxLength+"s |\n", i + 1, pokemon.getName());
        }

        System.out.println(border);
    }
    
    
    
    
    
    
    // Method to print Pokemon details with border
    public static void printPokemonDetailsWithBorder(PokemonAttribute pokemon) {
        // Define fixed column width
        int columnWidth = 25;

        // Prepare the border line
        String border = "+" + "-".repeat(columnWidth + 1) + "+";

        // Print the top border
        System.out.println(border);

        // Print the name row
        String NameLabel = "Name:";
        System.out.printf("| %s %-"+ (columnWidth - NameLabel.length() - 2) +"s |\n", NameLabel, pokemon.getName());

        // Print type 1 and type 2 rows
        String type1Label = "Type 1:";
        String type2Label = "Type 2:";
        String emptyType2 = pokemon.getType2().isEmpty() ? " " : pokemon.getType2();
        System.out.printf("| %s %-"+ (columnWidth - type1Label.length() - 2) +"s |\n", type1Label, pokemon.getType1());
        System.out.printf("| %s %-"+ (columnWidth - type2Label.length() - 2) +"s |\n", type2Label, emptyType2);

       
        // Print HP, Attack, Defense, Speed, and Rarity rows
        String HPLabel = "HP:";
        String AttackLabel = "Attack:";
        String DefenseLabel = "Defense:";
        String SpeedLabel = "Speed:";
        String RarityLabel = "Rarity:";
        System.out.printf("| %s %-"+ (columnWidth - HPLabel.length() - 2) +"s |\n", HPLabel, pokemon.getHealth());
        System.out.printf("| %s %-"+ (columnWidth - AttackLabel.length() - 2) +"s |\n", AttackLabel, pokemon.getAttack());
        System.out.printf("| %s %-"+ (columnWidth - DefenseLabel.length() - 2) +"s |\n", DefenseLabel, pokemon.getDefense());
        System.out.printf("| %s %-"+ (columnWidth - SpeedLabel.length() - 2) +"s |\n", SpeedLabel, pokemon.getSpeed());
        System.out.printf("| %s %-"+ (columnWidth - RarityLabel.length() - 2) +"s |\n", RarityLabel, pokemon.getRarity());
        

        // Print the bottom border
        System.out.println(border);
    }
    
    
    
    
    
    
    
    // Method to print PokeBall with text colour
    public static void printPokeBallsWithColour(PokemonCatchSettings pokemon) {
        String colorCode;
        String coloredBall;

        switch (pokemon.getBall()) {
            case "Poke Ball":
                colorCode = "\u001B[31m"; // Red
                break;
            case "Great Ball":
                colorCode = "\u001B[34m"; // Blue
                break;
            case "Ultra Ball":
                colorCode = "\u001B[33m"; // Yellow
                break;
            case "Master Ball":
                colorCode = "\u001B[35m"; // Purple
                break;
            default:
                colorCode = "\u001B[0m"; // Reset (default color)
                break;
        }

        coloredBall = colorCode + pokemon.getBall() + "\u001B[0m"; // Reset color after the text
        System.out.println("You got 1 "+ coloredBall+" !");
    }
    
}
