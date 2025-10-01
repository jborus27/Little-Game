import java.util.List;

public class Spell {
    int dmgRoll;
    int times;
    int dmgType;
    List<String> components;
    String attackType;
    public Spell(int dmgRoll, int times, int dmgType, Boolean ranged) {
        Die spellAttack = new Die (1,dmgRoll);
    }
    private void castSpell() {
        // set dmg to random dmg roll
        Die d20 = new Die(1, 20);
        if (attackType == "ranged") {
            int hit = d20.rollDie();
            Monster.
        } else if (attackType == "autoRadius") {

        }
    }
}
