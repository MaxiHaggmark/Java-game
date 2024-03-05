import java.util.List;
import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Grunt extends Enemy {


	public Grunt(int damage, int health, int attackSpeed, List<Integer> xSpawnPoints, List<Integer> ySpawnPoints) {
		super(damage, health, attackSpeed, xSpawnPoints, ySpawnPoints);
	}

	@Override
	public void attack(Player player) {

		
	}

	@Override
	public void spawnYourself() {

             
             Random random = new Random();
             int index = random.nextInt(xSpawnPoints.size());


           
             xLocation = xSpawnPoints.get(index);
             yLocation = ySpawnPoints.get(index);

      
	}
	
	  void renderGrunt(GraphicsContext gc) {
		  gc.setFill(Color.BLACK);
	        gc.fillRect(xLocation, yLocation, 50, 50);
	        
	    }

	 
}
