public class Die {
    int min, max;
    public Die(int min, int max) {
        this.min = min;
        this.max = max;
    }
    public int rollDie() {
        int result;
        result = min + (int)(Math.random() * ((max - min) + 1));
        return result;
    }
        // roll a die with min 1 & max 20.
    Die d20 = new Die(1,20);
    public int rolld20() {
        return d20.rollDie();
    }
    // roll a die with min 1 & max 12.
    Die d12 = new Die(1,12);
    public int rolld12() {
        return d12.rollDie();
    }
    // roll a die with min 1 & max 10.
    Die d10 = new Die(1,10);
    public int rolld10() {
        return d10.rollDie();
    }
    // roll a die with min 1 & max 8.
    Die d8 = new Die(1,8);
    public int d8() {
        return d8.rollDie();
    }
    // roll a die with min 1 & max 6.
    Die d6 = new Die(1,6);
    public int rolld6() {
        return d6.rollDie();
    }
    // roll a die with min 1 & max 4.
    Die d4 = new Die(1,12);
    public int rolld4() {
        return d4.rollDie();
    }
    // roll a die with min 1 & max 100.
    Die d100 = new Die(1,100);
    public int rolld100() {
        return d100.rollDie();
    }

}

