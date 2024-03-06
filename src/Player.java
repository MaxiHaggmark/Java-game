import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.shape.Rectangle;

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

	public Player(int damage, int health, int attackSpeed, int xLocation, int yLocation) {
		this.damage = damage;
		this.health = health;
		this.attackSpeed = attackSpeed;
		this.xLocation = xLocation;
		this.yLocation = yLocation;
		spriteDefault = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
		spriteRight = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
		spriteLeft = new Image("Images/cowboyspriteplaceholderleft.png", 75, 100, false, false);
		gun = new Weapon();
		hitBox = new Rectangle(xLocation, yLocation, 500, 500);
	}

	public void Attack() {

	}

	public void drawYourself(GraphicsContext gc) {
		gc.drawImage(spriteDefault, xLocation, yLocation);
	}


	  public void movePlayer(KeyCode keyPressed) {
	    
	          	            
	         if (keyPressed.isArrowKey()) {           // hijacka din switch, ska fixa de snyggare eller flytta de. Behövde bara testa om de gick att skjuta åt olika håll
	            switch (keyPressed) {
	                case UP:
	                    yLocation = yLocation - 10;
	                    xTest = 0;
	                    yTest = -7;		
	                    System.out.println("klick");
	                    spriteDefault = spriteRight;
	                    break;
	                case DOWN:
	                    yLocation = yLocation + 10;
	                    xTest = 0;
	                    yTest = 7;
	                    spriteDefault = spriteRight;
	                    break;
	                case LEFT:
	                    xLocation = xLocation - 10;
	                    xTest = -7;
	                    yTest = 0;
	                    spriteDefault = spriteLeft;
	                    break;
	                case RIGHT:
	                    xLocation = xLocation + 10;
	                    xTest = 7;
	                    yTest = 0;
	                    spriteDefault = spriteRight;
	                    
	                    break;
	                default:
	                    break;
	            }
	            
	            gun.attack(xLocation, yLocation, xTest, yTest);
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
		return hitBox;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}
	
	
	
}
