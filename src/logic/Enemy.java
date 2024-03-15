package logic;
/**
 * Superklass för fiendetyperna sheriff och grunt.
 * @author vicfu062
 */

import javafx.scene.shape.Rectangle;

public abstract class Enemy {
	private int damage;
	private int health;

	protected int xLocation;
	protected int yLocation;

	public Enemy(int damage, int health) {
		this.damage = damage;
		this.health = health;
	}


	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	protected abstract void attack(Player player2, int xLocation2, int yLocation2);

	public abstract Rectangle getHitBox();


	public int getDamage() {
		return damage;
	}


	public void setDamage(int damage) {
		this.damage = damage;
	}

}
