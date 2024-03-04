import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


import java.util.ArrayList;

import java.util.List;


public class Weapon {
	
	private List<Bullet> bullets;
	 private GraphicsContext gc;
	
	
	   public Weapon() {
	        bullets = new ArrayList<>();
	    }
	  
	  public Weapon(GraphicsContext gc) {
	        this.gc = gc;
	        bullets = new ArrayList<>();
	    }
	
	public void attack(int spawnX, int spawnY, int dirX, int dirY) {
    Bullet bullet = new Bullet(spawnX, spawnY, dirX, dirY);
    bullets.add(bullet);
	System.out.println("Tst");
	}

	
	
	public List<Bullet> getBullets() {
	        return bullets;
	    }
	
	   public void updateBullets() {
	        for (Bullet bullet : bullets) {
	            bullet.update();        
	        }	
	    }
	   
	   public void renderBullets() {
	        for (Bullet bullet : bullets) {
	            gc.setFill(bullet.getFill());
	            gc.fillOval(bullet.getTranslateX(), bullet.getTranslateY(), bullet.getRadius(), bullet.getRadius());
	            System.out.println("Render");
	        }
	    }
	
           
	   
}
