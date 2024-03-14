import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class Player {
	private int damage;
	private int health;
	private int attackSpeed;
	private int width = 50;
	private int height = 50;
	private int xLocation;
	private int yLocation;
	private int xTest;
	private int yTest; // riktning och hastighet på skotten
	private Weapon gun;
	private Image spriteDefault;
	private Image spriteRight;
	private Image spriteLeft;
	private Rectangle hitBox;
	private boolean poweredUp;
	private Image powerUpStatus;
	private Image powerUpStatusRight;
	private Image hearts;

	public Player(int damage, int health, int attackSpeed, int xLocation, int yLocation) {
		this.damage = damage;
		this.health = health;
		this.attackSpeed = attackSpeed;
		this.xLocation = xLocation;
		this.yLocation = yLocation;
		spriteDefault = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
		spriteRight = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
		spriteLeft = new Image("Images/cowboyspriteplaceholderleft.png", 75, 100, false, false);
		powerUpStatus = new Image("Images/cowboyspriteplaceholderpower.png", 75, 100, false, false);
		powerUpStatusRight = new Image("Images/cowboyspriteplaceholderpowerright.png", 75, 100, false, false);
		hearts = new Image("Images/heart.png", 30, 30, false, false);

		gun = new Weapon();
		hitBox = new Rectangle(xLocation, yLocation, 75, 100);
	}

	public void Attack() {

	}

	public void drawYourself(GraphicsContext gc) {
		gc.drawImage(spriteDefault, xLocation, yLocation);

	}

	public void heartBar(GraphicsContext gc) {
		for (int i = 0; i < health; i++) {
			gc.drawImage(hearts, i * 40 + 25, 0);
		}
	}

	public void scoreBar(WaveHandler waveHandler, GraphicsContext gc) {
		gc.setFont(new Font(36));
		gc.setFill(Color.BLACK);
		gc.fillText("Score: " + waveHandler.getScore(), 1100, 30);
	}

	public void movePlayer(KeyCode keyPressed) {
		if (!keyPressed.isArrowKey()) {
			return;
		}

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

		setDefaultSprite(keyPressed);
		gun.attack(xLocation, yLocation, xTest, yTest);
	}

	public void setDefaultSprite(KeyCode keypressed) {
		switch (keypressed) {
		case UP:
			spriteDefault = poweredUp ? powerUpStatusRight : spriteRight;
			break;
		case DOWN:
			spriteDefault = poweredUp ? powerUpStatusRight : spriteRight;
			break;
		case LEFT:
			spriteDefault = poweredUp ? powerUpStatus : spriteLeft;
			break;
		case RIGHT:
			spriteDefault = poweredUp ? powerUpStatusRight : spriteRight;
			break;
		default:
			break;
		}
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

	public Image getSprite() {
		return spriteDefault;
	}

	public Image getSpriteRight() {
		return spriteRight;
	}

	public void setSprite(Image sprite) {
		this.spriteDefault = sprite;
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

	public boolean isPoweredUp() {
		return poweredUp;
	}

	public void setPoweredUp(boolean poweredUp) {
		this.poweredUp = poweredUp;
	}

}
