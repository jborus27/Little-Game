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
}
