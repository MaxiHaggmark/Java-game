import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;


public abstract class Enemy {
	private int damage;
	private int health;
	private int attackSpeed;
	private Player player;
	
	static List<Integer> xSpawnPoints = Arrays.asList(100, 200, 300, 400, 900);
	static List<Integer> ySpawnPoints = Arrays.asList(100, 200, 300, 400, 500);
	//private ArrayList<Integer> xSpawnPoints;
		//private ArrayList<Integer> ySpawnPoints;
	
	protected int xLocation;
	protected int yLocation;
	
	
	
	public Enemy(int damage, int health, int attackSpeed, List<Integer> xSpawnPoints, List<Integer> ySpawnPoints) {
		this.damage = damage;
		this.health = health;
		this.attackSpeed = attackSpeed;
		 Enemy.xSpawnPoints = xSpawnPoints;
         Enemy.ySpawnPoints = ySpawnPoints;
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

	
}
