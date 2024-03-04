import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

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
		sprite = new Image("Images/cowboyspriteplaceholder.png");
	}
	
	public void Attack() {

	}

	public void drawYourself(GraphicsContext gc) {
		gc.drawImage(sprite, xLocation, yLocation);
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
