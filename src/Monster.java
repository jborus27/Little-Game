import java.util.ArrayList;
public class Monster {
    String monsterName;
    ArrayList<String> dmgImm, dmgRes;
    int hp, maxhp, ac;
    public Monster(String monsterName, int hp, int maxhp, String dmgRes, String dmgImm, int ac){
        this.monsterName = monsterName;
        this.hp = hp;
        this.maxhp = maxhp;
        this.ac = ac;
    }
    private String checkList(ArrayList list) {
        int i;
        for(i)
    }
    public void takeDamage(int attRoll, int dmg, String dmgType) {
        if (attRoll < ac) {
            System.out.println("You make an attack on, " + monsterName + " but it skims away.");
        } else {
            if (dmgImm.contains(dmgType)) {
                dmg /= 2;
            }
            else if (dmgRes.contains(dmgType)){
                System.out.println(monsterName + " is resistant to your attack and takes no damage!");
            }
            else {
                if (dmg > hp) {
                    System.out.println("")
                }
            }
        }
    }
}
