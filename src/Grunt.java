import java.util.List;
import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class Grunt extends Enemy {

	private Weapon gun;
	private Player player;
	private int testx = 10;
	private int testy = 0;

	public Grunt(int damage, int health, int attackSpeed, List<Integer> xSpawnPoints, List<Integer> ySpawnPoints, Player player) {
		super(damage, health, attackSpeed, xSpawnPoints, ySpawnPoints);
		 this.player = player;
		gun = new Weapon();
		
		
	}

	//@Override
	public void attack() {
		Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), ev -> {
	      
		
			int dirX = 10 ;
            int dirY = 0;
            gun.attack(xLocation, yLocation, dirX, dirY);
	        
			
	    }));
	    timeline.setCycleCount(Timeline.INDEFINITE);
	    timeline.play();
		
	}

	@Override
	public void spawnYourself() {

             
             Random random = new Random();
             int index = random.nextInt(xSpawnPoints.size());


           
             xLocation = xSpawnPoints.get(index);
             yLocation = ySpawnPoints.get(index);
             
      
	}
	@Override
	 public void render(GraphicsContext gc) {
		  gc.setFill(Color.BLACK);
	        gc.fillRect(xLocation, yLocation, 25, 25);
	        
	    }

	public Weapon getGun() {
		return gun;
	}
	
	public void setPlayer(Player player) {
	    this.player = player;

	}

	
	
	 
}
