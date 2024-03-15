package logic;
/**
 * Klass för bossen, Sheriff, som ärver av Enemy. Rör sig mot spelarens plats med en fast hastighet.
 * @author vicfu062
 */
import java.util.Random;

import graphics.EntityRender;
import javafx.scene.shape.Rectangle;

public class Sheriff extends Enemy {

	private Weapon gun;
	private int xLocation;
	private int yLocation;
	private EntityRender eRender;
	private boolean bumped = false;
	public boolean sheriffKilled = false;
	
	public Sheriff(int damage, int health) {
		super(damage, health);
		gun = new Weapon();
		this.sheriffKilled = false;
		eRender = new EntityRender();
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
	
	public void spawnYourself() {
		xLocation = randomSpawnerX();
		yLocation = randomSpawnerY();
	}

	public Weapon getGun() {
		return gun;
	}

	@Override
	public void attack(Player player, int xLocation2, int yLocation2) {
		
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

	public int getxLocation() {
		return xLocation;
	}

	public int getyLocation() {
		return yLocation;
	}
	
	public boolean isSheriffKilled() {
		return sheriffKilled;
	}

	public void setSheriffKilled(boolean sheriffKilled) {
		this.sheriffKilled = sheriffKilled;
	}

	public EntityRender geteRender() {
		return eRender;
	}
	
	

}
