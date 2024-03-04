import java.util.ArrayList;


public abstract class Enemy {
	private int damage;
	private int health;
	private int attackSpeed;
	private ArrayList<Integer> xSpawnPoints;
	private ArrayList<Integer> ySpawnPoints;
	
	public Enemy(int damage, int health, int attackSpeed) {
		this.damage = damage;
		this.health = health;
		this.attackSpeed = attackSpeed;
	}
	
	public abstract void attack(Player player);
	
	public abstract void spawnYourself();
	
}
