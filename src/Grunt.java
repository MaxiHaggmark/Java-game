import java.util.List;
import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Grunt extends Enemy {

	private static Weapon gun;
	private int testx = 10;
	private int testy = 0;
	private boolean shotIsShot = false;
	private long lastShot = 0;
	private Image gruntSprite;
	
	private int tempLocationX;
	private int tempLocationY;

	public Grunt(int damage, int health, int attackSpeed) {
		super(damage, health, attackSpeed);
		gun = new Weapon();
		gruntSprite = new Image("Images/grunt.png", 75, 100, false, false);

	}

	// @Override
	public void attack(Player player, int xDirection, int yDirection) {
//		Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), ev -> {
//
//
//		}));
//		timeline.setCycleCount(Timeline.INDEFINITE);
//		timeline.play();

		if (shotIsShot && System.currentTimeMillis() - lastShot >= 1000) {
			shotIsShot = false;
		}
		if (!shotIsShot && System.currentTimeMillis() - lastShot >= 1000) {
			lastShot = System.currentTimeMillis();
			shotIsShot = true;
//			int dirX = player.getXLocation();
//			int dirY = player.getYLocation();
			if (player.getXLocation() <= 700) {
				gun.attack(xLocation, yLocation, xDirection /-75, yDirection / 75);
			} else if (player.getYLocation() <= 450) {
				gun.attack(xLocation, yLocation, xDirection / 75, yDirection / -75);
			} else if (player.getXLocation() <= 700 && player.getYLocation() <= 450) {
				gun.attack(xLocation, yLocation, xDirection / -75, yDirection / -75);
			} else {
			gun.attack(xLocation, yLocation, xDirection / 75, yDirection / 75);
			}
		}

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
	public void spawnYourself() {
		xLocation = randomSpawnerX();
		yLocation = randomSpawnerY();

	}

	@Override
	public void render(GraphicsContext gc) {
		gc.drawImage(gruntSprite, xLocation, yLocation);		
//		gc.setFill(Color.BLACK);
//		gc.fillRect(xLocation, yLocation, 25, 25);

	}

	public static Weapon getGun() {
		return gun;
	}
	
	@Override
	public Rectangle getHitBox() {   // fattar inte riktigt hur dehär funkar
		return new Rectangle(tempLocationX, tempLocationY, 5, 5);
	}


}
