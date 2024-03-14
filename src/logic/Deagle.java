package logic;
/**
 * Klass som ärver av klasen "powerup" som ritar ut en bild som modifierar spelarens sprite och damage vid kollision.
 * @author maxha735
 */

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class Deagle extends Powerup {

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
		player.setDamage(player.getDamage() + 1);
		long delay = 10000L;
		TimerTask change = new TimerTask() {
			public void run() {
				player.setDamage(player.getDamage() - 1);
			}
		};
		timer.schedule(change, delay);
	}

	public void changeSprite(Player player) {
		player.setPoweredUp(true);
		long delay = 10000L;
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
