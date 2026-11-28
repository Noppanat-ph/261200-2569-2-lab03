public class Character {
    private int level;
    private double hp;
    private double mana;
    private double baseRunSpeed;

    private Swords sword;
    private Shields shield;

    public Character(int _level, double _baseRunSpeed){
        this.level = _level;
        this.baseRunSpeed = _baseRunSpeed;
        this.hp = maxHP();
        this.mana = maxMana();

        this.sword = null;
        this.shield = null;
    }

    public double maxHP(){
        return 100 + 10*level;
    }

    public double maxMana(){
        return 50 + 2*level;
    }

    public void levelUp(){
        level++;
        hp += 10;
        mana += 2;
    }

    public void equipSword(Swords _sword){
        this.sword = _sword;
    }

    public void equipShield(Shields _shield){
        this.shield = _shield;
    }

    public double maxRunSpeed(){
        return baseRunSpeed * (0.1 + 0.03 * level);
    }

    public double runSpeed(){
        double speed = maxRunSpeed();
        if(sword != null){
            speed -= sword.runSpeedDecrease(baseRunSpeed);
        }
        if(shield != null){
            speed -= shield.runSpeedDecrease(baseRunSpeed);
        }

        return Math.max(0, speed);
    }

    public void takeDamage(double damage){
        if(shield != null){
            damage -= shield.defense();
            IO.println("**กันได้ ลด damage ไป " + shield.defense() + " **");
        }
        damage = Math.max(0, damage);
        hp = Math.max(0, hp - damage);
        IO.println("**ได้รับ damage ไป " + damage + " **");
    }

    public void attack(Character enemy){
        if(sword == null){
            IO.println("**ใส่ดาบก่อน ไม่มีดาบตีไม่ได้!!**");
            return;
        }
        IO.println("**โจมตีสำเร็จ**");
        enemy.takeDamage(sword.damage());
    }

    public void status(){
        IO.println("--------------------------------------------------");
        IO.println("Level : " + level);
        IO.println("HP : " + hp + " / " + maxHP());
        IO.println("Mana : " + mana + " / " + maxMana());
        IO.println("Run Speed : " + runSpeed() + " / " + maxRunSpeed());
        IO.println("Sword : " + (sword != null ? "Equipped" : "None"));
        IO.println("Shield : " + (shield != null ? "Equipped" : "None"));
        IO.println("--------------------------------------------------");
    }
}
