import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class HPUP extends Powerup {
	private Image heartSprite;
	private int tempLocationX;
	private int tempLocationY;
	boolean collisionDetected = false;
	private Rectangle hitBox;
	private Image powerUpStatus;
	private Timer timer = new Timer("Timer");

	public HPUP() {
		heartSprite = new Image("Images/heart.png", 50, 50, false, false);
		hitBox = new Rectangle(tempLocationX, tempLocationY, 500, 500);
		powerUpStatus = new Image("Images/cowboyspriteplaceholderpower.png", 75, 100, false, false);
	}

	public static int randomSpawnerX() {
		int randX = new Random().nextInt(1330 - 75) + 75;
		return randX;
	}

	public static int randomSpawnerY() {
		int randY = new Random().nextInt(830 - 75) + 75;
		return randY;
	}

	@Override
	public void spawnYourself(GraphicsContext gc) {
		tempLocationX = randomSpawnerX();
		tempLocationY = randomSpawnerY();
		gc.drawImage(heartSprite, tempLocationX, tempLocationY);

	}

	public void drawYourself(GraphicsContext gc) {

		gc.drawImage(heartSprite, tempLocationX, tempLocationY);

//		if (collisionDetected = true)
//			gc.setFill(Color.DARKGOLDENROD);
//		gc.fillRect(tempLocationX, tempLocationY, 32, 32);

	}
	
	public void getPower(Player player) {
		player.setHealth(player.getHealth() + 10);
	}
	
	
	public void changeSprite(Player player) {
		player.setSprite(powerUpStatus);
		long delay = 10L;
	    TimerTask change = new TimerTask() {
	        public void run() {
	            player.setSprite(player.getSpriteRight());
	        }
	};
    timer.schedule(change, delay);
	}
	
	public Rectangle getHitBox() {
		return hitBox;
	}

	public Image getHeartSprite() {
		return heartSprite;
	}
	

}
