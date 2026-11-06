package Jobsheet8.Tugas;

public class WalkingZombie extends Zombie {
    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        if (level == 1) {
            health += (int) (health * 0.1);
        } else if (level == 2) {
            health += (int) (health * 0.3);
        } else if (level == 3) {
            health += (int) (health * 0.4);
        }
        health = Math.min(health, 100);
    }

    @Override
    public void destroyed() {
        health -= (int) (health * 20 / 100);
    }

    @Override
    public String getZombieInfo() {
        String info = "Walking Zombie Data =\n";
        info += super.getZombieInfo() + "\n";
        return info;
    }
}
