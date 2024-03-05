import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class HPUP extends Powerup {
	private Image heartSprite;
	private int tempLocationX;
	private int tempLocationY;
	boolean collisionDetected = false;

	public HPUP() {
		heartSprite = new Image("Images/heart.png", 50, 50, false, false);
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

	public void checkBounds(Player player) {

		double playerRightX = player.getXLocation() + player.getWidth();
		double playerBottomY = player.getYLocation() + player.getHeight();
		double heartRightX = tempLocationX + heartSprite.getWidth();
		double heartBottomY = tempLocationY + heartSprite.getHeight();

		if (player.getXLocation() < heartRightX && playerRightX > tempLocationX && player.getYLocation() < heartBottomY
				&& playerBottomY > tempLocationY) {
			collisionDetected = true;
		} else {
			collisionDetected = false;
		}
	}

}
