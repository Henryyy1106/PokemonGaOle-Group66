public class PokemonAttribute {
    private String name;
    private String type1;
    private String type2;
    private int hp;
    private int attack;
    private int defense;
    private int speed;
    private String rarity;

    //constructor
  	public PokemonAttribute(String n,String t1,String t2, int h,int a,int d,int s,String r) {
  		name = n;
  		type1 = t1;
  		type2 = t2;
  		attack = a;
  		hp = h;
  		speed = s;
  		defense = d;
  		rarity = r;
  	}
  	
  	
  	//setter/getter
  	public String getName() {
  		return name;
  	}

  	public String getType1() {
  		return type1;
  	}
  	
  	public String getType2() {
  		return type2;
  	}
  	
  	
  	public int getHealth() {
  		return hp;
  	}
  	
  	
  	public int getAttack() {
  		return attack;
  	}
  	
  	public int getDefense() {
  		return defense;
  	}
  	
  	public int getSpeed() {
  		return speed;
  	}
  	
  	
  	public String getRarity() {
  		return rarity;
  	}
  	
    public int calculateDamage(PokemonAttribute chosenPokemon) {
        int baseDamage = attack;
        double effectiveness = getEffectiveness(type1, chosenPokemon.getType1());
        return (int) (baseDamage * effectiveness);
    }


    private double getEffectiveness(String attackType, String defenseType) {
        if (attackType.equals("Fighting") && defenseType.equals("Normal") ||
        	attackType.equals("Fighting") && defenseType.equals("Rock") ||
        	attackType.equals("Fighting") && defenseType.equals("Steel") ||
        	attackType.equals("Fighting") && defenseType.equals("Ice") ||
        	attackType.equals("Fighting") && defenseType.equals("Dark") ||
        	attackType.equals("Poison") && defenseType.equals("Grass") ||
        	attackType.equals("Poison") && defenseType.equals("Fairy") ||
        	attackType.equals("Ground") && defenseType.equals("Poison") ||
        	attackType.equals("Ground") && defenseType.equals("Rock") ||
        	attackType.equals("Ground") && defenseType.equals("Steel") ||
        	attackType.equals("Ground") && defenseType.equals("Fire") ||
        	attackType.equals("Ground") && defenseType.equals("Electric") ||
        	attackType.equals("Flying") && defenseType.equals("Fighting") ||
        	attackType.equals("Flying") && defenseType.equals("Bug") ||
        	attackType.equals("Flying") && defenseType.equals("Grass") ||
        	attackType.equals("Rock") && defenseType.equals("Flying") ||
        	attackType.equals("Rock") && defenseType.equals("Bug") ||
        	attackType.equals("Rock") && defenseType.equals("Fire") ||
        	attackType.equals("Rock") && defenseType.equals("Ice") ||
        	attackType.equals("Bug") && defenseType.equals("Grass") ||
        	attackType.equals("Bug") && defenseType.equals("Psychic") ||
        	attackType.equals("Bug") && defenseType.equals("Dark") ||
        	attackType.equals("Ghost") && defenseType.equals("Ghost") ||
        	attackType.equals("Ghost") && defenseType.equals("Psychic") ||
        	attackType.equals("Steel") && defenseType.equals("Rock") ||
        	attackType.equals("Steel") && defenseType.equals("Ice") ||
        	attackType.equals("Steel") && defenseType.equals("Fairy") ||
        	attackType.equals("Fire") && defenseType.equals("Bug") ||
        	attackType.equals("Fire") && defenseType.equals("Steel") ||
        	attackType.equals("Fire") && defenseType.equals("Grass") ||
        	attackType.equals("Fire") && defenseType.equals("Ice") ||
        	attackType.equals("Water") && defenseType.equals("Ground") ||
        	attackType.equals("Water") && defenseType.equals("Rock") ||
        	attackType.equals("Water") && defenseType.equals("Fire") ||
        	attackType.equals("Electric") && defenseType.equals("Flying") ||
        	attackType.equals("Electric") && defenseType.equals("Water") ||
        	attackType.equals("Grass") && defenseType.equals("Ground") ||
        	attackType.equals("Grass") && defenseType.equals("Rock") ||
        	attackType.equals("Grass") && defenseType.equals("Water") ||
        	attackType.equals("Ice") && defenseType.equals("Ground") ||
        	attackType.equals("Ice") && defenseType.equals("Flying") ||
        	attackType.equals("Ice") && defenseType.equals("Grass") ||
        	attackType.equals("Ice") && defenseType.equals("Dragon") ||
        	attackType.equals("Psychic") && defenseType.equals("Fighting") ||
        	attackType.equals("Psychic") && defenseType.equals("Poison") ||
        	attackType.equals("Dragon") && defenseType.equals("Dragon") ||
        	attackType.equals("Dark") && defenseType.equals("Ghost") ||
        	attackType.equals("Dark") && defenseType.equals("Psychic") ||
        	attackType.equals("Fairy") && defenseType.equals("Fighting") ||
        	attackType.equals("Fairy") && defenseType.equals("Dragon") ||
        	attackType.equals("Fairy") && defenseType.equals("Dark") 
        		) {
            return 2.0;
        } else if (attackType.equals("Normal") && defenseType.equals("Rock") ||
                   attackType.equals("Normal") && defenseType.equals("Steel") ||
                   attackType.equals("Fighting") && defenseType.equals("Poison")||
                   attackType.equals("Fighting") && defenseType.equals("Flying")||
                   attackType.equals("Fighting") && defenseType.equals("Bug")||
                   attackType.equals("Fighting") && defenseType.equals("Psychic")||
                   attackType.equals("Fighting") && defenseType.equals("Fairy")||
                   attackType.equals("Poison") && defenseType.equals("Poison")||
                   attackType.equals("Poison") && defenseType.equals("Ground")||
                   attackType.equals("Poison") && defenseType.equals("Rock")||
                   attackType.equals("Poison") && defenseType.equals("Ghost")||
                   attackType.equals("Ground") && defenseType.equals("Bug")||
                   attackType.equals("Ground") && defenseType.equals("Grass")||
                   attackType.equals("Flying") && defenseType.equals("Rock")||
                   attackType.equals("Flying") && defenseType.equals("Steel")||
                   attackType.equals("Flying") && defenseType.equals("Electric")||
                   attackType.equals("Bug") && defenseType.equals("Fighting")||
                   attackType.equals("Bug") && defenseType.equals("Poison")||
                   attackType.equals("Bug") && defenseType.equals("Flying")||
                   attackType.equals("Bug") && defenseType.equals("Ghost")||
                   attackType.equals("Bug") && defenseType.equals("Steel")||
                   attackType.equals("Bug") && defenseType.equals("Fire")||
                   attackType.equals("Bug") && defenseType.equals("Fairy")||
                   attackType.equals("Rock") && defenseType.equals("Fighting")||
                   attackType.equals("Rock") && defenseType.equals("Ground")||
                   attackType.equals("Rock") && defenseType.equals("Steel")||
                   attackType.equals("Ghost") && defenseType.equals("Dark")||
                   attackType.equals("Steel") && defenseType.equals("Steel")||
                   attackType.equals("Steel") && defenseType.equals("Fire")||
                   attackType.equals("Steel") && defenseType.equals("Water")||
                   attackType.equals("Steel") && defenseType.equals("Electirc")||
                   attackType.equals("Fire") && defenseType.equals("Rock") ||
                   attackType.equals("Fire") && defenseType.equals("Fire") ||
                   attackType.equals("Fire") && defenseType.equals("Water") ||
                   attackType.equals("Fire") && defenseType.equals("Dragon") ||
                   attackType.equals("Water") && defenseType.equals("Grass") ||
                   attackType.equals("Water") && defenseType.equals("Water") ||
                   attackType.equals("Water") && defenseType.equals("Dragon") ||
                   attackType.equals("Electric") && defenseType.equals("Electric") ||
                   attackType.equals("Electric") && defenseType.equals("Grass") ||
                   attackType.equals("Electric") && defenseType.equals("Dragon") ||
                   attackType.equals("Grass") && defenseType.equals("Poison") ||
                   attackType.equals("Grass") && defenseType.equals("Flying") ||
                   attackType.equals("Grass") && defenseType.equals("Bug") ||
                   attackType.equals("Grass") && defenseType.equals("Steel") ||
                   attackType.equals("Grass") && defenseType.equals("Fire") ||
                   attackType.equals("Grass") && defenseType.equals("Grass") ||
                   attackType.equals("Grass") && defenseType.equals("Dragon") ||
                   attackType.equals("Ice") && defenseType.equals("Steel") ||
                   attackType.equals("Ice") && defenseType.equals("Fire") ||
                   attackType.equals("Ice") && defenseType.equals("Water") ||
                   attackType.equals("Ice") && defenseType.equals("Ice") ||
                   attackType.equals("Psychic") && defenseType.equals("Steel") ||
                   attackType.equals("Psychic") && defenseType.equals("Psychic") ||
                   attackType.equals("Dragon") && defenseType.equals("Steel") ||
                   attackType.equals("Dark") && defenseType.equals("Fighting") ||
                   attackType.equals("Dark") && defenseType.equals("Dark") ||
                   attackType.equals("Dark") && defenseType.equals("Fairy") ||
                   attackType.equals("Fairy") && defenseType.equals("Poison") ||
                   attackType.equals("Fairy") && defenseType.equals("Steel") ||
                   attackType.equals("Fairy") && defenseType.equals("Fire")
 
        		) {
            return 0.5;
            
        } else if (attackType.equals("Normal") && defenseType.equals("Ghost") ||
        		   attackType.equals("Fighting") && defenseType.equals("Ghost") ||
        		   attackType.equals("Poison") && defenseType.equals("Steel") ||
                   attackType.equals("Ground") && defenseType.equals("Flying")||
                   attackType.equals("Ghost") && defenseType.equals("Normal")||
                   attackType.equals("Electric") && defenseType.equals("Ground")||
                   attackType.equals("Psychic") && defenseType.equals("Dark")||
                   attackType.equals("Dragon") && defenseType.equals("Fairy")
              
                
     		) {
         return 0.15;
        
        
        
        }else {
            return 1.0;
        }
    }
  public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) {
            hp = 0; 
        }
    }
    

    @Override
    public String toString() {
        return "Pokemon: " + name + "\n" +
               "Type 1: " + type1 + "\n" +
               "Type 2: " + (type2 != null ? type2 : "None") + "\n" +
               "HP: " + hp + "\n" +
               "Attack: " + attack + "\n" +
               "Defense: " + defense + "\n" +
               "Speed: " + speed + "\n" +
               "Rarity: " + rarity + "\n";
    }
}
