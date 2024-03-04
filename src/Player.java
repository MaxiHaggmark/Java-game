import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class Player {
	private int damage;
	private int health;
	private int attackSpeed;
	private int xLocation;
	private int yLocation;
	private Weapon gun;
	private Image sprite;

	public Player(int damage, int health, int attackSpeed, int xLocation, int yLocation) {
		this.damage = damage;
		this.health = health;
		this.attackSpeed = attackSpeed;
		this.xLocation = xLocation;
		this.yLocation = yLocation;
		sprite = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
	}

	public void Attack() {

	}

	public void drawYourself(GraphicsContext gc) {
		gc.drawImage(sprite, xLocation, yLocation);
	}

	public void movePlayer(KeyCode keyPressed) {
		switch (keyPressed) {
		case UP:
			yLocation = yLocation - 10;
			break;
		case DOWN:
			yLocation = yLocation + 10;
			break;
		case LEFT:
			xLocation = xLocation - 10;
			break;
		case RIGHT:
			xLocation = xLocation + 10;
			break;
		default:
			break;
		}

	}

	public boolean isMovementKey(KeyCode keyPressed) {
		if (keyPressed.isArrowKey()) {
			return true;
		} else {
			return false;
		}
	}

	public Image getSprite() {
		return sprite;
	}

	public int getXLocation() {
		return xLocation;
	}

	public int getYLocation() {
		return yLocation;
	}
	
	

}
