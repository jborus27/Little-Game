public class weapon {
    int dmgRoll;
    String name;
    String description;
    String dmgType;
    Boolean proficiency;
    public weapon(int dmgRoll, String name, String description, String dmgType, Boolean proficiency) {
        this.dmgRoll = dmgRoll;
        this.name = name;
        this.description = description;
        this.dmgType = dmgType;
        this.proficiency = proficiency;
    }
}
