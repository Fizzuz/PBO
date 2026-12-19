package Jobsheet9Polimorfisme.Tugas1;

public class JumpingZombie extends Zombie {
    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int percent = switch (level) {
            case 1 -> 30;
            case 2 -> 40;
            case 3 -> 50;
            default -> 0;
        };
        if (percent > 0) {
            health = Math.min(100, health + (health * percent / 100));
        }
    }

    @Override
    public void destroyed() {
        health -= health * 10 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Jumping Zombie Data\n" + super.getZombieInfo();
    }
}