package logic;

/**
 * Subklass till superklassen "Enemy", skapar och ritar fiender som kan skjuta åt spelarens riktning.
 * @author vicfu062
 */

import java.util.Random;

import graphics.EntityRender;
import graphics.SpawnableRender;
import javafx.scene.shape.Rectangle;

public class Grunt extends Enemy {

	private static SpawnableRender wRender;
	private static EntityRender eRender;
	private static Weapon gun;
	private int xLocation;
	private int yLocation;

	public Grunt(int damage, int health, int attackSpeed) {
		super(damage, health, attackSpeed);
		gun = new Weapon();
		wRender = new SpawnableRender();
		eRender = new EntityRender();

	}

	// @Override
	public void attack(Player player, int xDirection, int yDirection) {

		double dirX = player.getXLocation() - xLocation;
		double dirY = player.getYLocation() - yLocation;
		double length = Math.sqrt(dirX * dirX + dirY * dirY);
		dirX /= length;
		dirY /= length;

		int bulletSpeed = 3;
		gun.attack(xLocation, yLocation, (int) (dirX * bulletSpeed), (int) (dirY * bulletSpeed));

	}

	public static int randomSpawnerX() {
		int randX = new Random().nextInt(1300 - 75) + 75;
		return randX;
	}

	public static int randomSpawnerY() {
		int randY = new Random().nextInt(800 - 75) + 75;
		return randY;
	}

	public void spawnYourself() {
		xLocation = randomSpawnerX();
		yLocation = randomSpawnerY();

	}

	public static Weapon getGun() {
		return gun;
	}

	public static SpawnableRender getWRender() {
		return wRender;
	}
	
	public static EntityRender getERender() {
		return eRender;
	}

	@Override
	public Rectangle getHitBox() {
		return new Rectangle(xLocation, yLocation, 75, 100);
	}

	public int getxLocation() {
		return xLocation;
	}

	public int getyLocation() {
		return yLocation;
	}
	

}
