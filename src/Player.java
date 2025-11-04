import java.util.HashMap;
public class Player extends Creature {
    //variables
    private String firstName, lastName;
    private int hp, maxhp, ac, armor;
    //variables list
    String[] variables = {"str", "dex", "wis", "cha"};
    //hashmaps
    public HashMap<String, Integer> stats = new HashMap<>();
    public HashMap<String, Integer> mods = new HashMap<>();
    
    public Player(String initName, int str, int dex, int wis, int cha) { 

        //create a first and last name for the character by splitting the input of name
        String[] Names = initName.split(" ");
        if(Names.length > 1){
            firstName = Names[0];
            lastName = Names[1];
        }
        else{
        System.out.println("Please input a valid name-- first and last seperated by a space.");
        }

        //set all variables to the given parameters
        stats.put("str", str);
        stats.put("dex", dex);
        stats.put("wis", wis);
        stats.put("cha", cha);

        //set mods for each stat
        for(int i = 0; i<4; i++) {
            int temp = stats.get(variables[i]);
            mods.put(variables[i], (temp-10)/2);
        }

        //set ac based on mod
        ac = 10 + mods.get("dex");

        //set hp based on str mod
        maxhp = 90 + stats.get("str");
        hp = maxhp;
    }
    public String getfirstName(){
        return firstName;
    }
    public String getlastName(){
        return lastName;
    }
    public void printSheet() {
        System.out.println("Name: " + firstName + " " + lastName);
        for(int i = 0; i < 4; i++){
            System.out.println("Your " + variables[i] + " score is " + stats.get(variables[i]));
        }
    }
}

