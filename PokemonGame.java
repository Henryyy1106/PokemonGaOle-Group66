import java.util.List;
import java.util.Scanner;

import javax.swing.JOptionPane;

import java.util.Collections;

public class PokemonGame {
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      
        
        while (true) {
            PokemonGameUIDesign.typeText("Enter 0 to play, 1 to quit: ", 30);
            String play = input.nextLine();

            try {
                int num = Integer.parseInt(play);
                if (num == 1) {
                	PokemonGameUIDesign.typeText("Exiting the game... Thanks for playing!",30);
                    break;
                } 
                
                else if (num == 0) {
                    startGame(input);
                } 
                
                else {
                	PokemonGameUIDesign.typeText("Invalid input. Please enter either 0 or 1.",30);
                }
            }
            
            catch (NumberFormatException e) {
            	PokemonGameUIDesign.typeText("Invalid input. Please enter either 0 or 1.",30);
            }
        }
        
        input.close();
    }
	
	
	
	
	
	
	public static void startGame(Scanner input) {
		PokemonGameUIDesign.typeText("Starting the game... Let's catch some Pokémon!",30);
		PokemonGameUIDesign.typeText("Here are 5 Pokémon you may encounter:",30);

		// Shuffle the list to get a random selection
        List<PokemonAttribute> pokemonList = PokemonList.getPokemonList();
        Collections.shuffle(pokemonList);

        // Display the first 5 Pokémon from the shuffled list with a border
        List<PokemonAttribute> selectedPokemon = pokemonList.subList(0, 5);
        PokemonGameUIDesign.printWithBorder(selectedPokemon);

        System.out.println();
        PokemonGameUIDesign.typeText("Before the battle begins, throw PokéBalls to catch Pokémon!", 30);
        PokemonGameUIDesign.typeText("There are two Pokémon waiting for you to catch! Good luck!", 30);
        PokemonGameUIDesign.typeText("Here are 3 Pokémon you can choose to accompany you on your journey! Take your pick and get ready for adventure!:", 30);

        Collections.shuffle(pokemonList);

        List<PokemonAttribute> journeyPokemon = pokemonList.subList(0, 3);
        PokemonGameUIDesign.printWithBorder(journeyPokemon);
        
        
        
        
        
        
        // Prompt the user to choose one Pokémon
        System.out.println();
        PokemonGameUIDesign.typeText("Enter the number of the Pokémon you want to catch (1-3): ",30);
        int choice = 0; // Initialize choice outside try block

        while (true) {
            try {
                choice = Integer.parseInt(input.nextLine());

                if (choice < 1 || choice > 3) {
                	PokemonGameUIDesign.typeText("Invalid choice. Please enter a number between 1 and 3.",30);
                } 
                
                else {
                    break;
                }
            }
            
            catch (NumberFormatException e) {
            	PokemonGameUIDesign.typeText("Invalid input. Please enter a number between 1 and 3.",30);
            }
        }

        
        
        
        
        
        // Collect the chosen Pokémon
        PokemonAttribute chosenPokemon = pokemonList.get(choice - 1);
        PokemonGameUIDesign.typeText("Congratulations! You've caught " + chosenPokemon.getName() + "!",30);
        System.out.println();
        PokemonGameUIDesign.typeText("Here are the details of the Pokémon-----"+chosenPokemon.getName(), 30);
        PokemonGameUIDesign.printPokemonDetailsWithBorder(chosenPokemon);
        

        System.out.println();
        PokemonGameUIDesign.typeText("Now let's choose your second Pokémon!",30);

        Collections.shuffle(pokemonList);
        
        List<PokemonAttribute> journeyPokemon2 = pokemonList.subList(0, 3);
        PokemonGameUIDesign.printWithBorder(journeyPokemon2);

        System.out.println();

        
        
        
        
        
        // Prompt the user to choose one Pokémon
        PokemonGameUIDesign.typeText("Enter the number of the Pokémon you want to catch (1-3): ",30);
        int choice2 = 0; // Initialize choice outside try block

        while (true) {
            try {
                choice2 = Integer.parseInt(input.nextLine());

                if (choice2 < 1 || choice2 > 3) {
                	PokemonGameUIDesign.typeText("Invalid choice. Please enter a number between 1 and 3.",30);
                } 
                
                else {
                    break;
                }
            } 
            
            catch (NumberFormatException e) {
            	PokemonGameUIDesign.typeText("Invalid input. Please enter a number between 1 and 3.",30);
            }
        }
        
        

        
        
        
        // Collect the second chosen Pokémon
        PokemonAttribute chosenPokemon2 = pokemonList.get(choice2 - 1);
        PokemonGameUIDesign.typeText("Congratulations! You've caught " + chosenPokemon2.getName() + "!",30);
        System.out.println();
        PokemonGameUIDesign.typeText("Here are the details of the Pokémon-----"+chosenPokemon2.getName(), 30);
        PokemonGameUIDesign.printPokemonDetailsWithBorder(chosenPokemon2);
        
        System.out.println();
        PokemonGameUIDesign.typeText("Now get ready for battle! Do your best to defeat the wild Pokémon and add them to your team!", 30);
        PokemonGameUIDesign.typeText("Starting the battle...", 30);
        PokemonGameUIDesign.typeText("TWO WILD POKÉMON APPEARED!!!", 30);
        
        Collections.shuffle(pokemonList);
        
        PokemonAttribute wildPokemon1 = pokemonList.get(0);
        System.out.println();
        
        
        // Display the details of wildPokemon1
        PokemonGameUIDesign.typeText("Here are the details of the wild Pokémon-----"+wildPokemon1.getName(), 30);
        PokemonGameUIDesign.printPokemonDetailsWithBorder(wildPokemon1);
        
        PokemonAttribute wildPokemon2 = pokemonList.get(1);
        System.out.println();
        
        
        // Display the details of wildPokemon2
        PokemonGameUIDesign.typeText("Here are the details of the wild Pokémon-----"+wildPokemon2.getName(), 30);
        PokemonGameUIDesign.printPokemonDetailsWithBorder(wildPokemon2);
       
        
        // Start the battle
   
        PokemonBattle battle = new PokemonBattle(chosenPokemon, chosenPokemon2, wildPokemon1, wildPokemon2);
        battle.startBattle(input);
        
        
        // Catch Pokémon after battle
        PokemonCatch catcher = new PokemonCatch();
        catcher.catchPokemon(input, wildPokemon1.getName(), wildPokemon2.getName());
        
        
	}
	
	
	
		
}
