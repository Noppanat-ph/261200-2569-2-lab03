public class Shields {
    private int level;
    private double baseDefense;

    public Shields(int _level, double _baseDefense){
        this.level = _level;
        this.baseDefense = _baseDefense;
    }

    public void levelUp(){
        level++;
    }

    public int getLevel(){
        return level;
    }

    public double defense(){
        return baseDefense * (1 + 0.05 * level);
    }

    public double runSpeedDecrease(double baseRunSpeed){
        return baseRunSpeed * (0.1 + 0.08 * level);
    }
}
