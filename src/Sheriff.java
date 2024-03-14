import java.util.List;
import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Sheriff extends Enemy {

	private Weapon gun;
	private int testx = 10;
	private int testy = 0;
	private boolean shotIsShot = false;
	private long lastShot = 0;
	private Image gruntSprite;
	private boolean bumped = false;

	private int tempLocationX;
	private int tempLocationY;
	
	public Sheriff(int damage, int health, int attackSpeed) {
		super(damage, health, attackSpeed);
		gun = new Weapon();
		gruntSprite = new Image("Images/sheriff.png", 150, 150, false, false);

	}

	// @Override
	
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

	public Weapon getGun() {
		return gun;
	}

	@Override
	protected void attack(Player player, int xLocation2, int yLocation2) {
		
		 double movementSpeed = 1.0;	  
		    if (xLocation < player.getXLocation()) {
		        xLocation += movementSpeed; 
		    } else if
		    (xLocation > player.getXLocation()) {
		        xLocation -= movementSpeed; 
		    }
		  
		    if (yLocation < player.getYLocation()) {
		        yLocation += movementSpeed; 
		    } 
		    else if (yLocation > player.getYLocation()) {
		        yLocation -= movementSpeed; 
		    }
	}
	@Override
	public Rectangle getHitBox() {
		return new Rectangle(xLocation, yLocation, 125, 125);
	}

	public boolean isBumped() {
		return bumped;
	}

	public void setBumped(boolean bumped) {
		this.bumped = bumped;
	}
	

}
