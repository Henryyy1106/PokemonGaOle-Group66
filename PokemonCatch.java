import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;

public class PokemonCatch {
    private ArrayList<String> pokemonCaught = new ArrayList<>();

    public void catchPokemon(Scanner input, String pokemonToCatch, String pokemonToCatch2) {
        Random randomnum = new Random();
        String targetPokemon = "";
        String confirmation;
        int counter = 0;

        System.out.println();
        System.out.println("Now it's time to catch Pokémon!");

        while (counter < 2) {
            counter++;
            while (true) {
                System.out.printf("Which Pokémon would you like to catch? (1 for %s or 2 for %s): ", pokemonToCatch, pokemonToCatch2);
                System.out.println();
                String pokemonChoice = input.nextLine();

                if (pokemonChoice.equals("1")) {
                    targetPokemon = pokemonToCatch;
                } 
                
                else if (pokemonChoice.equals("2")) {
                    targetPokemon = pokemonToCatch2;
                } 
                
                else {
                    System.out.println("Please enter 1 or 2.");
                    
                    continue;
                }

                System.out.printf("Are you sure you want to catch %s? (Yes/No): ", targetPokemon);
                System.out.println();
                
                do {
                    confirmation = input.nextLine();
                    if (confirmation.equalsIgnoreCase("yes") || confirmation.equalsIgnoreCase("no")) {
                        break;
                    } 
                    
                    else {
                        System.out.print("Please enter yes or no: ");
                        
                    }
                } 
                
                while (!confirmation.equalsIgnoreCase("yes") && !confirmation.equalsIgnoreCase("no"));

                if (confirmation.equalsIgnoreCase("yes")) {
                    break;
                }
            }

            PokemonCatchSettings pokemon1 = new PokemonCatchSettings(0.4, "Poke Ball", targetPokemon);
            PokemonCatchSettings pokemon2 = new PokemonCatchSettings(0.6, "Great Ball", targetPokemon);
            PokemonCatchSettings pokemon3 = new PokemonCatchSettings(0.8, "Ultra Ball", targetPokemon);
            PokemonCatchSettings pokemon4 = new PokemonCatchSettings(1, "Master Ball", targetPokemon);

            double ballChance = randomnum.nextDouble();

            if (ballChance >= 0 && ballChance < 0.49) {
                if (attemptCatch(input, pokemon1,counter)) break;
            } 
            
            else if (ballChance >= 0.5 && ballChance <= 0.74) {
                if (attemptCatch(input, pokemon2,counter)) break;
            } 
            
            else if (ballChance >= 0.75 && ballChance <= 0.89) {
                if (attemptCatch(input, pokemon3,counter)) break;
            } 
            
            else {
                if (attemptCatch(input, pokemon4,counter)) break;
                
            }

            if (counter == 2) {
                
                break;
            }
        }
    }

    private boolean attemptCatch(Scanner input, PokemonCatchSettings pokemon, int counter) {
        Random randomnum = new Random();
        double catchChance = randomnum.nextDouble();
        
        // Print the colored PokéBall name
        PokemonGameUIDesign.printPokeBallsWithColour(pokemon);
        

        

        if (catchChance < pokemon.getChance()) {
        	System.out.println();
            PokemonGameUIDesign.typeText("Catching......", 200);
            System.out.println();
            System.out.printf("Congratulations! You caught %s!\n", pokemon.getPokemon());
            pokemonCaught.add(pokemon.getPokemon());
            return true; // Catch successful, exit the loop
        } 
        
        else {
        	System.out.println();
        	PokemonGameUIDesign.typeText("Catching......", 200);
        	System.out.println();
            System.out.println("The Pokémon got away!");
            System.out.println();
        }

        if (counter < 2) { // Only prompt if the number of attempts is less than 2
            while (true) {
            	System.out.println();
                System.out.println("Would you like to try catching again? (Yes/No): ");
                String chance = input.nextLine();

                if (chance.equalsIgnoreCase("yes")) {
                    return false; // Try again
                } else if (chance.equalsIgnoreCase("no")) {
                    return true; // Exit the loop
                } else {
                    System.out.println("Please enter yes or no.");
                }
            }
        }

        return true; // Exit after second attempt
    }

    public ArrayList<String> getPokemonCaught() {
        return pokemonCaught;
    }
}
