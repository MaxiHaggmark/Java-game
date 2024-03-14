package logic;

/**
 * Subklass till superklassen Powerup som ritar ut sig med en hitbox
 * Vid kollision får spelaren en mer health point.
 * @author maxha735
 */
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class HPUP extends Powerup {
	private int tempLocationX;
	private int tempLocationY;
	boolean collisionDetected = false;
	private Timer timer = new Timer("Timer");
	private boolean pickedUp;


	public static int randomSpawnerX() {
		int randX = new Random().nextInt(1330 - 75) + 75;
		return randX;
	}

	public static int randomSpawnerY() {
		int randY = new Random().nextInt(830 - 75) + 75;
		return randY;
	}

	public void spawnYourself() {
		tempLocationX = randomSpawnerX();
		tempLocationY = randomSpawnerY();
	}

	public void getPower(Player player) {
		player.setHealth(player.getHealth() + 1);
	}

	public void changeSprite(Player player) {
		player.setPoweredUp(true);
		long delay = 2000L;
		TimerTask change = new TimerTask() {
			public void run() {
				player.setPoweredUp(false);
			}
		};
		timer.schedule(change, delay);
	}

	public Rectangle getHitBox() {
		return new Rectangle(tempLocationX, tempLocationY, 50, 50);
	}

	public boolean isPickedUp() {
		return pickedUp;
	}

	public void setPickedUp(boolean pickedUp) {
		this.pickedUp = pickedUp;
	}

	public int getTempLocationX() {
		return tempLocationX;
	}

	public int getTempLocationY() {
		return tempLocationY;
	}
	

}
