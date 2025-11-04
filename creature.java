public class Creature() {
  //variables
    private String name;
    private int hp, maxhp, ac, armor;
  //variables list
    String[] variables = {"str", "dex", "wis", "cha"};
  //hashmaps
    public HashMap<String, Integer> stats = new HashMap<>();
    public HashMap<String, Integer> mods = new HashMap<>();
  //initialize a creature
  public Creature(String name, int str, int dex, int wis, int cha) { 
    this.name = name;
    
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
  public int getStat(String target){
      return mods.get(target);
  }
  public String getName(){
      return name;
  }
  public double getHP() {
      return hp;
  }
  public double getMaxHP() {
      return maxhp;
  }
  public int getAC() {
      return ac;
  }
  public void takeDamage(Creature enemy) {
    System.out.println("You were attacked!");
        if(attRoll < ac) {
            System.out.println(enemy.getName() + " misses! You take no damage.");
        }
        else if(attRoll == ac) {
            System.out.println(enemy.getName()  + "skims past you, but misses.");
        }
        else if(attRoll > ac) {
            if(armor > 0) {
                dmg -= armor;
                hp -= dmg;
                System.out.println("You take " + dmg + " damage. Your health is now " + hp + ".");
                }
            else{
                hp -= dmg;
                System.out.println("You take " + dmg + " damage. Your health is now " + hp + ".");
                }
            }
        }
  }
}
