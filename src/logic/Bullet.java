package logic;
/**
 * Klass för hur skotten ser ut, dess storlek, riktning, position och hitbox.
 * @author vicfu062
 */

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class Bullet extends Circle {

	private boolean isHit;

	private static int bulletSize = 10;
	private static Color bulletColor = Color.BLACK;

	private int dirX;
	private int dirY;

	private double tempLocationX;
	private double tempLocationY;

	public Bullet(int spawnX, int spawnY, int dirX, int dirY) {
		super(bulletSize, bulletColor);
		setTranslateX(spawnX);
		setTranslateY(spawnY);
		this.dirX = dirX;
		this.dirY = dirY;
		this.isHit = false;

	}

	public void update() {
		setTranslateX(getTranslateX() + dirX);
		tempLocationX = getTranslateX();
		setTranslateY(getTranslateY() + dirY);
		tempLocationY = getTranslateY();
	}

	public int getBulletSize() {
		return bulletSize;
	}

	public Rectangle getHitBox() { // fattar inte riktigt hur dehär funkar
		return new Rectangle(tempLocationX, tempLocationY, 10, 10);
	}

	public boolean isHit() {
		return isHit;
	}

	public void setHit(boolean isHit) {
		this.isHit = isHit;
	}

}