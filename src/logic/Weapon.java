package logic;
/**
 * Klass för vapnet som skjuter skotten i spelet. Hanterar skotten och dess riktning.
 * @author vicfu062
 */
import java.util.ArrayList;
import java.util.List;

public class Weapon {

	private List<Bullet> bullets;
	private long startShotCooldown = 0;
	private int Shotcooldown = 400;

	public Weapon() {
		bullets = new ArrayList<>();
	}

	public void attack(int spawnX, int spawnY, int dirX, int dirY) {
		long currentTime = System.currentTimeMillis();
		if (currentTime - startShotCooldown >= Shotcooldown) {
			Bullet bullet = new Bullet(spawnX, spawnY + 45, dirX, dirY);
			bullets.add(bullet);
			startShotCooldown = currentTime;
		}

	}

	public List<Bullet> getBullets() {
		return bullets;
	}

	public void updateBullets() {
		for (Bullet bullet : bullets) {
			bullet.update();
		}
	}

}
