public class Main {
    public static void main(String[] args){
        Character steve = new Character(20,100);
        Character zombie = new Character(5,80);
        IO.println("--สถานะเริ่มต้น--");
        steve.status();
        zombie.status();

        steve.levelUp();
        steve.levelUp();
        steve.levelUp();

        IO.println("--ใส่ดาบ--");
        Swords ironSword = new Swords(3,30);
        steve.equipSword(ironSword);
        steve.status();

        steve.levelUp();
        steve.levelUp();

        IO.println("--ใส่โล่--");
        Shields stoneShield = new Shields(2,40);
        steve.equipShield(stoneShield);
        steve.status();

        IO.println("--ตี zombie--");
        steve.attack(zombie);
        zombie.status();

        IO.println("--โดน zombie ตี--");
        zombie.attack(steve);
        steve.status();

        Swords goldSword = new Swords(4,40);
        zombie.equipSword(goldSword);
        zombie.attack(steve);
        steve.status();
    }
}
    