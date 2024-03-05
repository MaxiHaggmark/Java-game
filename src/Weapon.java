import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;


import java.util.ArrayList;

import java.util.List;


public class Weapon{
	
	private List<Bullet> bullets;
	 private long startShotCooldown = 0; 
	    private int Shotcooldown = 400;
	
	
	   public Weapon() {
	        bullets = new ArrayList<>();
	    }
	  
	 
	
	public void attack(int spawnX, int spawnY, int dirX, int dirY) {
		  long currentTime = System.currentTimeMillis(); 
	        if (currentTime - startShotCooldown >= Shotcooldown) {
    Bullet bullet = new Bullet(spawnX, spawnY + 45, dirX, dirY);
    System.out.println("till attack");
    bullets.add(bullet);
    startShotCooldown = currentTime;
	        }
	
	
	
	
	}

	
	
	public List<Bullet> getBullets() {
	        return bullets;
	    }
	
	   public void updateBullets() {
	        for (Bullet bullet : bullets) {
	            bullet.update();        
	        }	
	    }
	   
	   public void renderBullets(GraphicsContext gc) {
			
	        for (Bullet bullet : bullets) {
	        	
	            gc.setFill(bullet.getFill());
	            gc.fillOval(bullet.getTranslateX(), bullet.getTranslateY(), bullet.getBulletSize(), bullet.getBulletSize());
	            System.out.println("render");
	        }
	    }

	
	
           
	   
}
