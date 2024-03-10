import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;


public abstract class Enemy {
	private int damage;
	private int health;
	private int attackSpeed;
	private Player player;
	//private ArrayList<Integer> xSpawnPoints;
		//private ArrayList<Integer> ySpawnPoints;
	
	protected int xLocation;
	protected int yLocation;
	

	
	public Enemy(int damage, int health, int attackSpeed) {
		this.damage = damage;
		this.health = health;
		this.attackSpeed = attackSpeed;
	}
	
	//public abstract void attack(Player player);
	
	public abstract void spawnYourself();
		
	
	
	public abstract void render(GraphicsContext gc);
		
	
	
	
	 public int getXLocation() {
         return xLocation;
     }

     public int getYLocation() {
         return yLocation;
     }
     
     protected void setXLocation(int xLocation) {
         this.xLocation = xLocation;
     }

     protected void setYLocation(int yLocation) {
         this.yLocation = yLocation;
     }
     

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	protected abstract void attack(Player player2, int xLocation2, int yLocation2);

	public abstract Rectangle getHitBox();
	
}
