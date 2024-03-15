package logic;
/**
 * Klass för spelarens variabler, t.ex health, damage, position.
 * Uppdaterar även spelarens plats med knapptryck.
 * @author maxha735
 * @author vicfu062
 */
import graphics.EntityRender;
import graphics.SpawnableRender;
import javafx.scene.input.KeyCode;
import javafx.scene.shape.Rectangle;

public class Player {
	private int damage;
	private int health;
	private int width = 50;
	private int height = 50;
	private int xLocation;
	private int yLocation;
	private int xTest;
	private KeyCode lastDirection = KeyCode.RIGHT;
	private int yTest; // riktning och hastighet på skotten
	private Weapon gun;
	private SpawnableRender wRender;
	private boolean poweredUp;

	public Player(int damage, int health, int xLocation, int yLocation) {
		this.damage = damage;
		this.health = health;
		this.xLocation = xLocation;
		this.yLocation = yLocation;

		gun = new Weapon();
		wRender = new SpawnableRender();
	}

	public void Attack() {

	}

	public void movePlayer(KeyCode keyPressed, EntityRender eRender) {
		if (!keyPressed.isArrowKey()) {
			return;
		}
		this.lastDirection = keyPressed;
		switch (keyPressed) {
		case UP:
			if (yLocation <= 45) {
				return;
			}
			yLocation = yLocation - 20;
			xTest = 0;
			yTest = -7;
			break;
		case DOWN:
			if (yLocation >= 760) {
				return;
			}
			yLocation = yLocation + 20;
			xTest = 0;
			yTest = 7;
			break;
		case LEFT:
			if (xLocation <= 45) {
				return;
			}
			xLocation = xLocation - 20;
			xTest = -7;
			yTest = 0;
			break;
		case RIGHT:
			if (xLocation >= 1278) {
				return;
			}
			xLocation = xLocation + 20;
			xTest = 7;
			yTest = 0;
			break;
		default:
			break;
		}
		gun.attack(xLocation, yLocation, xTest, yTest);
	}

	public boolean isMovementKey(KeyCode keyPressed) {
		if (keyPressed.isArrowKey()) {
			return true;
		}
		return false;
	}

	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public int getXLocation() {
		return xLocation;
	}

	public int getYLocation() {
		return yLocation;
	}

	public Weapon getGun() {
		return gun;
	}

	public SpawnableRender getWRender() {
		return wRender;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public Rectangle getHitBox() {
		return new Rectangle(xLocation, yLocation, 75, 100);
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public void setPoweredUp(boolean poweredUp) {
		this.poweredUp = poweredUp;
	}

	public KeyCode getLastDirection() {
		return lastDirection;
	}

	public boolean isPoweredUp() {
		return poweredUp;
	}

}
