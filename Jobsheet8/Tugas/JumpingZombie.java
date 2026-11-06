package Jobsheet8.Tugas;

public class JumpingZombie extends Zombie {
    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        if (level == 1) {
            health += (int) (health * 0.3);
        } else if (level == 2) {
            health += (int) (health * 0.4);
        } else if (level == 3) {
            health += (int) (health * 0.5);
        }
        health = Math.min(health, 100);
    }

    @Override
    public void destroyed() {
        health -= (int) (health * 10 / 100);
    }

    @Override
    public String getZombieInfo() {
        String info = "Jumping Zombie Data =\n";
        info += super.getZombieInfo() + "\n";
        return info;
    }
}
