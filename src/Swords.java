public class Swords {
    private int level;
    private double baseDamage;

    public Swords(int _level, double _baseDamage){
        this.level = _level;
        this.baseDamage = _baseDamage;
    }

    public void levelUp(){
        level++;
    }

    public int getLevel(){
        return level;
    }

    public double damage(){
        return baseDamage * (1 + 0.1 * level);
    }

    public double runSpeedDecrease(double baseRunSpeed){
        return baseRunSpeed * (0.1 + 0.04 * level);
    }
}
