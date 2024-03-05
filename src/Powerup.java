import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class Powerup {
	private Image powerUpStatus;
	private Timer timer = new Timer("Timer");
	
	
	public Powerup() {
		powerUpStatus = new Image("Images/cowboyspriteplaceholderpower.png", 75, 100, false, false);
		
	}
	
	public void changeSprite(Player player) {
		player.setSprite(powerUpStatus);
		long delay = 10L;
	    TimerTask change = new TimerTask() {
	        public void run() {
	            player.setSprite(player.getSpriteRight());
	        }
	};
    timer.schedule(change, delay);
	}

	
	public abstract void spawnYourself(GraphicsContext gc);
	
}
