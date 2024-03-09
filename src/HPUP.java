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
	private Timer timer = new Timer("Timer");
	private boolean pickedUp;

	public HPUP() {
		heartSprite = new Image("Images/heart.png", 50, 50, false, false);
		hitBox = new Rectangle(tempLocationX, tempLocationY, 50, 50);
		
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

	public Image getHeartSprite() {
		return heartSprite;
	}

	public void setHeartSprite(Image heartSprite) {
		this.heartSprite = heartSprite;
	}

	public boolean isPickedUp() {
		return pickedUp;
	}

	public void setPickedUp(boolean pickedUp) {
		this.pickedUp = pickedUp;
	}
	
	
	
	

}
